package com.myecommerce.ssbackend.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.myecommerce.ssbackend.Support.DTO.CampionatoDto;
import com.myecommerce.ssbackend.Service.CampionatoService;
import org.springframework.beans.factory.annotation.    Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/campionati")
public class CampionatoController {

    @Autowired
    private  CampionatoService campionatoService;

    @GetMapping("/getAll")
    public ResponseEntity<?> getAll(@RequestParam(defaultValue = "0") int page,
                                    @RequestParam(defaultValue = "10") int size) {
        try {
            Page<CampionatoDto> campionati = campionatoService.getAll(page, size);
            return ResponseEntity.ok(campionati);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }//getAll

    @PostMapping("/add")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<?> addCampionato(@RequestBody CampionatoDto campionato) {
        try {
            CampionatoDto nuovoCampionato = campionatoService.addCampionato(campionato);
            return ResponseEntity.ok(nuovoCampionato);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }//addCampionato

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<?> deleteCampionato(@PathVariable Integer id) {
        try {
            campionatoService.deleteCampionato(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Errore durante l'eliminazione del campionato.");
        }
    }//deleteCampionato

}//CampionatoController
