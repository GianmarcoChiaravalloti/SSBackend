package com.myecommerce.ssbackend.Controller;

import com.myecommerce.ssbackend.Service.MagliaService;
import com.myecommerce.ssbackend.Support.DTO.MagliaDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/maglie")
public class MagliaController {

    @Autowired
    private MagliaService magliaService;

    @PostMapping("/add")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<?> addMaglia(@RequestBody MagliaDto magliaDto){
        try {
            MagliaDto nuovaMaglia = magliaService.addMaglia(magliaDto);
            return  ResponseEntity.ok(nuovaMaglia);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }//addMaglia

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<?> deleteMaglia(@PathVariable Integer id) {
        try {
            magliaService.deleteMaglia(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Errore durante l'eliminazione della maglia.");
        }
    }//deleteMaglia

    @GetMapping("/getAll")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<?> getAll(@RequestParam(defaultValue = "0") int page,
                                    @RequestParam(defaultValue = "10") int size){
        try {
            Page<MagliaDto> magliePage = magliaService.getAll(page, size);
            return ResponseEntity.ok(magliePage);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }//getAll

    @GetMapping("/disponibili")
    public ResponseEntity<?> getDisponibili(){
        try {
            List<MagliaDto> maglie = magliaService.getMaglieDisponibili();
            return ResponseEntity.ok(maglie);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }//getDisponibili

    @GetMapping("/disponibili/squadra/{squadraId}")
    public ResponseEntity<?> getDisponibiliBySquadra(@PathVariable Integer squadraId) {
        try {
            List<MagliaDto> maglie = magliaService.getMaglieDisponibiliBySquadra(squadraId);
            return ResponseEntity.ok(maglie);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }//getDisponibiliBySquadra

    @GetMapping("/disponibili/campionato/{campionatoId}")
    public ResponseEntity<?> getDisponibiliByCampionato(@PathVariable Integer campionatoId) {
        try {
            List<MagliaDto> maglie = magliaService.getMaglieDisponibiliByCampionato(campionatoId);
            return ResponseEntity.ok(maglie);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }//getDisponibiliByCampionato

}//MagliaController
