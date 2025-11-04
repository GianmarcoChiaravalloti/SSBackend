package com.myecommerce.ssbackend.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.myecommerce.ssbackend.Support.DTO.SquadraDto;
import com.myecommerce.ssbackend.Service.SquadraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/squadre")
public class SquadraController {

    @Autowired
    private  SquadraService squadraService;

    @PostMapping("/add")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<?> addSquadra(@RequestBody SquadraDto squadra) {
        try {
            SquadraDto nuovaSquadra = squadraService.addSquadra(squadra);
            return ResponseEntity.ok(nuovaSquadra);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }//addSquadra

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<?> deleteSquadra(@PathVariable Integer id) {
        try {
            squadraService.deleteSquadra(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Errore durante l'eliminazione della squadra.");
        }
    }//deleteSquadra

    @GetMapping("/getAll")
    public ResponseEntity<?> getAll(@RequestParam(defaultValue = "0") int page,
                                    @RequestParam(defaultValue = "10") int size) {
        try {
            Page<SquadraDto> squadre = squadraService.getAll(page, size);
            return ResponseEntity.ok(squadre);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }//getAll

}//SquadraController
