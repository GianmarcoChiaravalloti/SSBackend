package com.myecommerce.ssbackend.Service;

import com.myecommerce.ssbackend.Entity.Squadra;
import com.myecommerce.ssbackend.Repository.SquadraRepository;
import com.myecommerce.ssbackend.Support.DTO.SquadraDto;
import com.myecommerce.ssbackend.Support.Mapper.SquadraMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SquadraService {

    @Autowired
    private SquadraRepository squadraRepository;
    @Autowired
    private SquadraMapper squadraMapper;

    @Transactional
    public SquadraDto addSquadra(SquadraDto squadraDto) {
        Squadra squadra = squadraMapper.toEntity(squadraDto);
        Squadra saved = squadraRepository.save(squadra);
        return squadraMapper.toDto(saved);
    }//addSquadra

    @Transactional
    public void deleteSquadra(Integer id) {
        if (!squadraRepository.existsById(id)) {
            throw new RuntimeException("Squadra non trovata con id: " + id);
        }
        squadraRepository.deleteById(id);
    }//deleteSquadra

    @Transactional(readOnly = true)
    public Page<SquadraDto> getAll(int page, int size) {
        Page<Squadra> squadre = squadraRepository.findAll(PageRequest.of(page, size));
        List<SquadraDto> dtos = squadre.getContent().stream()
                .map(squadraMapper::toDto)
                .collect(Collectors.toList());
        return new PageImpl<>(dtos, squadre.getPageable(), squadre.getTotalElements());
    }//getAll

}//SquadraService
