package com.myecommerce.ssbackend.Service;

import com.myecommerce.ssbackend.Entity.DettaglioOrdine;
import com.myecommerce.ssbackend.Entity.Ordine;
import com.myecommerce.ssbackend.Entity.Stockmaglia;
import com.myecommerce.ssbackend.Entity.Utente;
import com.myecommerce.ssbackend.Repository.DettaglioOrdineRepository;
import com.myecommerce.ssbackend.Repository.OrdineRepository;
import com.myecommerce.ssbackend.Repository.StockmagliaRepository;
import com.myecommerce.ssbackend.Support.DTO.DettaglioOrdineDto;
import com.myecommerce.ssbackend.Support.DTO.OrdineDto;
import com.myecommerce.ssbackend.Support.DTO.OrdineRequestDto;
import com.myecommerce.ssbackend.Support.Mapper.OrdineMapper;
import com.myecommerce.ssbackend.Support.StatoOrdine;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.myecommerce.ssbackend.Repository.UtenteRepository;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.GrantedAuthority;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrdineService {

    @Autowired
    private OrdineRepository ordineRepository;
    @Autowired
    private DettaglioOrdineRepository dettaglioOrdineRepository;
    @Autowired
    private StockmagliaRepository stockmagliaRepository;
    @Autowired
    private UtenteRepository utenteRepository;
    @Autowired
    private OrdineMapper ordineMapper;

    @Transactional
    public OrdineDto createOrdine(OrdineRequestDto ordineRequestDto, Jwt jwt) {
        String utenteId = jwt.getSubject();

        Utente utente = utenteRepository.findById(utenteId)
                .orElseGet(() -> {
                    Utente nuovoUtente = new Utente();
                    nuovoUtente.setId(utenteId);
                    nuovoUtente.setEmail(jwt.getClaimAsString("email"));
                    nuovoUtente.setNome(jwt.getClaimAsString("given_name"));
                    nuovoUtente.setCognome(jwt.getClaimAsString("family_name"));

                    return utenteRepository.save(nuovoUtente);
                });

        Ordine nuovoOrdine = new Ordine();
        nuovoOrdine.setIdUtente(utente);
        nuovoOrdine.setData(Instant.now());
        nuovoOrdine.setStato(StatoOrdine.NUOVO.name());

        Ordine savedOrdine = ordineRepository.save(nuovoOrdine);

        BigDecimal totale = BigDecimal.ZERO;

        for (DettaglioOrdineDto dettaglioDto : ordineRequestDto.getDettagli()) {

            int updatedRows = stockmagliaRepository.decrementaQuantita(dettaglioDto.getStockmagliaId(), 1);
            if (updatedRows == 0) {
                throw new RuntimeException("Stock non sufficiente per la maglia con stock ID: " + dettaglioDto.getStockmagliaId());
            }
            DettaglioOrdine dettaglio = new DettaglioOrdine();
            dettaglio.setOrdine(savedOrdine);

            Stockmaglia stock = stockmagliaRepository.findById(dettaglioDto.getStockmagliaId())
                    .orElseThrow();
            dettaglio.setStockmaglia(stock);

            dettaglio.setPrezzoUnitario(dettaglioDto.getPrezzoUnitario());
            dettaglio.setNomeStampa(dettaglioDto.getNomeStampa());
            dettaglioOrdineRepository.save(dettaglio);

            totale = totale.add(dettaglioDto.getPrezzoUnitario());
        }

        OrdineDto ordineDto= ordineMapper.toDto(savedOrdine);
        ordineDto.setTotale(totale);
        return ordineDto;
    }//createOrdine

    @Transactional
    public OrdineDto confermaOrdine(Integer ordineId) {
        Ordine ordine = ordineRepository.findById(ordineId)
                .orElseThrow(() -> new RuntimeException("Ordine non trovato con id: " + ordineId));
        ordine.setStato(StatoOrdine.IN_ELABORAZIONE.name());
        Ordine ordineSalvato = ordineRepository.save(ordine);

        return ordineMapper.toDto(ordineSalvato);
    }//confermaOrdine

    @Transactional
    public OrdineDto spedisciOrdine(Integer ordineId) {
        Ordine ordine = ordineRepository.findById(ordineId)
                .orElseThrow(() -> new RuntimeException("Ordine non trovato con id: " + ordineId));

        if (!ordine.getStato().equals(StatoOrdine.IN_ELABORAZIONE.name())) {
            throw new RuntimeException("L'ordine non può essere spedito se non è in elaborazione.");
        }

        ordine.setStato(StatoOrdine.SPEDITO.name());
        Ordine ordineSalvato = ordineRepository.save(ordine);

        return ordineMapper.toDto(ordineSalvato);
    }//spedisciOrdine

    @Transactional
    public OrdineDto annullaOrdine(Integer ordineId, Jwt jwt) {
        Ordine ordine = ordineRepository.findById(ordineId)
                .orElseThrow(() -> new RuntimeException("Ordine non trovato con id: " + ordineId));

        String userID = jwt.getSubject();
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(role -> role.equals("ROLE_admin"));

        if (!isAdmin && (ordine.getIdUtente() == null || !ordine.getIdUtente().getId().equals(userID))) {
            throw new AccessDeniedException("Non hai i permessi per annullare questo ordine.");
        }

        if (ordine.getStato().equals(StatoOrdine.SPEDITO.name()) || ordine.getStato().equals(StatoOrdine.CONSEGNATO.name())) {
            throw new RuntimeException("Impossibile annullare un ordine già spedito o consegnato.");
        }

        ordine.setStato(StatoOrdine.ANNULLATO.name());

        List<DettaglioOrdine> dettagli = dettaglioOrdineRepository.findByOrdineId(ordineId);
        for (DettaglioOrdine dettaglio : dettagli) {
            if (dettaglio.getStockmaglia() != null && dettaglio.getStockmaglia().getId() != null) {
                stockmagliaRepository.incrementaQuantita(dettaglio.getStockmaglia().getId(), 1);
            } else {
                System.err.println("Attenzione: Dettaglio ordine ID " + dettaglio.getId() + " ha un riferimento stock nullo o invalido.");
            }
        }
        Ordine ordineSalvato = ordineRepository.save(ordine);

        OrdineDto dto = ordineMapper.toDto(ordineSalvato);
        BigDecimal totale = totaleOrdine(ordineId);
        dto.setTotale(totale);
        if (ordineSalvato.getIdUtente() != null) {
            dto.setIdUtenteId(ordineSalvato.getIdUtente().getId());
        }
        return dto;
    }//annullaOrdine

    @Transactional(readOnly = true)
    public List<OrdineDto> getAllOrdini() {

        List<Ordine> ordini = ordineRepository.findAll();

        List<OrdineDto> dtos = ordini.stream()
                .map(ordine -> {
                    OrdineDto dto = ordineMapper.toDto(ordine);
                    BigDecimal totale = totaleOrdine(ordine.getId());
                    dto.setTotale(totale);
                    if (ordine.getIdUtente() != null) {
                        dto.setIdUtenteId(ordine.getIdUtente().getId());
                    }
                    return dto;
                })
                .collect(Collectors.toList());

        return dtos;
    }//getAllOrdini

    private BigDecimal totaleOrdine(Integer ordineId) {
        if (ordineId == null) return BigDecimal.ZERO;
        List<DettaglioOrdine> dettagli = dettaglioOrdineRepository.findByOrdineId(ordineId);
        return dettagli.stream()
                .map(DettaglioOrdine::getPrezzoUnitario)
                .filter(java.util.Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }//totaleOrdine

    @Transactional(readOnly = true)
    public List<OrdineDto> getOrdineByUtente(String userId) {
        List<Ordine> ordini = ordineRepository.findByIdUtente_IdOrderByDataDesc(userId);

        List<OrdineDto> dtos = ordini.stream()
                .map(ordine -> {
                    OrdineDto dto = ordineMapper.toDto(ordine);
                    BigDecimal totale = totaleOrdine(ordine.getId());
                    dto.setTotale(totale);
                    if (ordine.getIdUtente() != null) {
                        dto.setIdUtenteId(ordine.getIdUtente().getId());
                    }
                    return dto;
                })
                .collect(Collectors.toList());

        return dtos;
    }//getOrdineByUtente

}//OrdineService

