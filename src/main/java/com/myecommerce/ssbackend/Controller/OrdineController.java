package com.myecommerce.ssbackend.Controller;

import com.myecommerce.ssbackend.Service.OrdineService;
import com.myecommerce.ssbackend.Support.DTO.OrdineDto;
import com.myecommerce.ssbackend.Support.DTO.OrdineRequestDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.List;


@RestController
@RequestMapping("/api/ordini")
public class OrdineController {

    @Autowired
    private OrdineService ordineService;

    @PostMapping("/create")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> createOrdine(@RequestBody OrdineRequestDto ordineRequest,
                                          @AuthenticationPrincipal Jwt jwt) {
        try {
            OrdineDto nuovoOrdineDto = ordineService.createOrdine(ordineRequest, jwt);
            return ResponseEntity.ok(nuovoOrdineDto);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }//createOrdine

    @PutMapping("/{id}/conferma")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<?> confermaOrdine(@PathVariable Integer id) {
        try {
            OrdineDto ordineConfermatoDto = ordineService.confermaOrdine(id);
            return ResponseEntity.ok(ordineConfermatoDto);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }//confermaOrdine

    @PutMapping("/{id}/spedisci")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<?> spedisciOrdine(@PathVariable Integer id) {
        try {
            OrdineDto ordineSpeditoDto = ordineService.spedisciOrdine(id);
            return ResponseEntity.ok(ordineSpeditoDto);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }//spedisciOrdine

    @PutMapping("/{id}/annulla")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> annullaOrdine(@PathVariable Integer id, @AuthenticationPrincipal Jwt jwt) { // Add Jwt principal
        try {
            OrdineDto ordineAnnullatoDto = ordineService.annullaOrdine(id, jwt);
            return ResponseEntity.ok(ordineAnnullatoDto);
        } catch (AccessDeniedException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Errore durante l'annullamento dell'ordine.");
        }
    }//annullaOrdine

    @GetMapping("/getAll")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<?> getAllOrdini() {
        try {
            List<OrdineDto> ordini= ordineService.getAllOrdini();
            return ResponseEntity.ok(ordini);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Errore nel recupero degli ordini: " + e.getMessage());
        }
    }//getAllOrdini

    @GetMapping("/my-orders")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> getOrdineByUtente(@AuthenticationPrincipal Jwt jwt) {
        try {
            String userId = jwt.getSubject();
            List<OrdineDto> ordini = ordineService.getOrdineByUtente(userId);
            return ResponseEntity.ok(ordini);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Errore nel recupero dei propri ordini: " + e.getMessage());
        }
    }//getOrdineByUtente

}//OrdineController
