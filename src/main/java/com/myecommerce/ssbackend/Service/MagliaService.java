package com.myecommerce.ssbackend.Service;

import com.myecommerce.ssbackend.Entity.Maglia;
import com.myecommerce.ssbackend.Entity.Stockmaglia;
import com.myecommerce.ssbackend.Repository.MagliaRepository;
import com.myecommerce.ssbackend.Repository.StockmagliaRepository;
import com.myecommerce.ssbackend.Support.DTO.MagliaDto;
import com.myecommerce.ssbackend.Support.Mapper.MagliaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MagliaService {

    @Autowired
    private MagliaRepository magliaRepository;
    @Autowired
    private MagliaMapper magliaMapper;
    @Autowired
    private StockmagliaRepository stockmagliaRepository;

    @Transactional
    public MagliaDto addMaglia(MagliaDto magliaDto) {
        Maglia maglia = magliaMapper.toEntity(magliaDto);
        Maglia saved = magliaRepository.save(maglia);
        return magliaMapper.toDto(saved);
    }//addMaglia

    @Transactional
    public void deleteMaglia(Integer id) {
        if (!magliaRepository.existsById(id)) {
            throw new RuntimeException("Maglia non trovata con id: " + id);
        }
        List<Stockmaglia> stockAssociato = stockmagliaRepository.findByIdMaglia_Id(id);
        stockmagliaRepository.deleteAll(stockAssociato);

        magliaRepository.deleteById(id);
    }//deleteMaglia

    @Transactional(readOnly = true)
    public Page<MagliaDto> getAll(int page, int size){
        return magliaRepository.findAll(PageRequest.of(page, size))
                .map(magliaMapper::toDto);
    }//getAll

    @Transactional(readOnly = true)
    public List<MagliaDto> getMaglieDisponibili() {
        return magliaRepository.findMaglieWithStockGreaterThanZero().stream()
                .map(magliaMapper::toDto)
                .collect(Collectors.toList());
    }//getMaglieDisponibili

    @Transactional(readOnly = true)
    public List<MagliaDto> getMaglieDisponibiliBySquadra(Integer squadraId) {
        return magliaRepository.findBySquadraWithStock(squadraId).stream()
                .map(magliaMapper::toDto)
                .collect(Collectors.toList());
    }//getMaglieDisponibiliBySquadra

    @Transactional(readOnly = true)
    public List<MagliaDto> getMaglieDisponibiliByCampionato(Integer campionatoId) {
        return magliaRepository.findByCampionatoWithStock(campionatoId).stream()
                .map(magliaMapper::toDto)
                .collect(Collectors.toList());
    }//getMaglieDisponibiliByCampionato

}//MagliaService
