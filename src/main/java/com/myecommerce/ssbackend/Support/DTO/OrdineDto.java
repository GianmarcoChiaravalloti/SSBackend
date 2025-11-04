package com.myecommerce.ssbackend.Support.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;

@Data
public class OrdineDto implements Serializable {
    Integer id;
    @NotNull
    Instant data;
    @NotNull
    @Size(max = 255)
    String stato;
    String idUtenteId;

    BigDecimal totale;

}//OrdineDto