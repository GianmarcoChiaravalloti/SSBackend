package com.myecommerce.ssbackend.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.myecommerce.ssbackend.Support.DTO.StockmagliaDto;
import com.myecommerce.ssbackend.Service.StockmagliaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/stock")
public class StockmagliaController {

    @Autowired
    private StockmagliaService stockmagliaService;

    @PostMapping("/add")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<?> addStock(@RequestBody StockmagliaDto stock) {
        try {
            StockmagliaDto nuovoStock = stockmagliaService.addStock(stock);
            return ResponseEntity.ok(nuovoStock);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }//addStock

    @GetMapping("/maglia/{magliaId}")
    public ResponseEntity<?> getStockByMaglia(@PathVariable Integer magliaId) {
        try {
            List<StockmagliaDto> stock = stockmagliaService.getStockByMaglia(magliaId);
            return ResponseEntity.ok(stock);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }//getStockByMaglia

    @PutMapping("/{id}/quantity")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<?> updateStockQuantity(
            @PathVariable Integer id,
            @RequestBody Map<String, Integer> quantityUpdate) {

        Integer newQuantity = quantityUpdate.get("quantity");
        if (newQuantity == null) {
            return ResponseEntity.badRequest().body("Deve contenere la chiave 'quantity' con un valore numerico.");
        }
        try {
            StockmagliaDto updatedStock = stockmagliaService.updateStockQuantity(id, newQuantity);
            return ResponseEntity.ok(updatedStock);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Errore durante l'aggiornamento della quantità.");
        }
    }//updateStockQuantity

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<?> deleteStock(@PathVariable Integer id){
        try {
            stockmagliaService.deleteStock(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Errore durante l'eliminazione dello stock.");
        }
    }//deleteStock

}//StockmagliaController
