package com.myecommerce.ssbackend.Service;

import com.myecommerce.ssbackend.Entity.Campionato;
import com.myecommerce.ssbackend.Repository.CampionatoRepository;
import com.myecommerce.ssbackend.Support.DTO.CampionatoDto;
import com.myecommerce.ssbackend.Support.Mapper.CampionatoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CampionatoService {

    @Autowired
    private CampionatoRepository campionatoRepository;
    @Autowired
    private CampionatoMapper campionatoMapper;

    @Transactional(readOnly = true)
    public Page<CampionatoDto> getAll(int page, int size) {
        Page<Campionato> campionati = campionatoRepository.findAll(PageRequest.of(page, size));
        List<CampionatoDto> dtos = campionati.getContent().stream()
                .map(campionatoMapper::toDto)
                .collect(Collectors.toList());
        return new PageImpl<>(dtos, campionati.getPageable(), campionati.getTotalElements());
    }//getAll

    @Transactional
    public CampionatoDto addCampionato(CampionatoDto campionatoDto) {
        Campionato campionato = campionatoMapper.toEntity(campionatoDto);
        Campionato saved = campionatoRepository.save(campionato);
        return campionatoMapper.toDto(saved);
    }//addCampionato

    @Transactional
    public void deleteCampionato(Integer id) {
        if (!campionatoRepository.existsById(id)) {
            throw new RuntimeException("Campionato non trovato con id: " + id);
        }
        campionatoRepository.deleteById(id);
    }//deleteCampionato

}//CampionatoService
