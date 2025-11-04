package com.myecommerce.ssbackend.Support.DTO;

import lombok.Value;

import java.io.Serializable;

@Value
public class SquadraDto implements Serializable {
    Integer id;
    String nome;
    String img;
    CampionatoDto idcampionato;
}//SquadraDto
