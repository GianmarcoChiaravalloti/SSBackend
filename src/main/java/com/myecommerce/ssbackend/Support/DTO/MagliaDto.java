package com.myecommerce.ssbackend.Support.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;
import java.math.BigDecimal;

@Value
public class MagliaDto implements Serializable {
    Integer id;
    @NotNull
    String tipo;
    @NotNull
    BigDecimal prezzo;
    @Size(max = 255)
    String img;
    SquadraDto squadra;
}//MagliaDto
