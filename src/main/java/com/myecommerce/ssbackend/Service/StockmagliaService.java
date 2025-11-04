package com.myecommerce.ssbackend.Service;

import com.myecommerce.ssbackend.Entity.Stockmaglia;
import com.myecommerce.ssbackend.Repository.StockmagliaRepository;
import com.myecommerce.ssbackend.Support.DTO.StockmagliaDto;
import com.myecommerce.ssbackend.Support.Mapper.StockmagliaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StockmagliaService {

    @Autowired
    private StockmagliaRepository stockmagliaRepository;
    @Autowired
    private StockmagliaMapper stockmagliaMapper;

    @Transactional(readOnly = true)
    public List<StockmagliaDto> getStockByMaglia(Integer magliaId) {
        return stockmagliaRepository.findByIdMaglia_Id(magliaId).stream()
                .map(stockmagliaMapper::toDto)
                .collect(Collectors.toList());
    }//getStockByMaglia

    @Transactional
    public StockmagliaDto addStock(StockmagliaDto stockDto) {
        Stockmaglia stock = stockmagliaMapper.toEntity(stockDto);
        Stockmaglia saved = stockmagliaRepository.save(stock);
        return stockmagliaMapper.toDto(saved);
    }//addStock

    @Transactional
    public void deleteStock(Integer id) {
        stockmagliaRepository.deleteById(id);
    }//deleteStock

    @Transactional
    public StockmagliaDto updateStockQuantity(Integer stockId, Integer newQuantity) {
        if (newQuantity < 0) {
            throw new IllegalArgumentException("La quantità non può essere negativa.");
        }
        Stockmaglia stock = stockmagliaRepository.findById(stockId)
                .orElseThrow(() -> new RuntimeException("Stock non trovato con id " + stockId));

        stock.setQuantita(newQuantity);
        Stockmaglia updated = stockmagliaRepository.save(stock);
        return stockmagliaMapper.toDto(updated);
    }//updateStockQuantity

}//StockmagliaService
