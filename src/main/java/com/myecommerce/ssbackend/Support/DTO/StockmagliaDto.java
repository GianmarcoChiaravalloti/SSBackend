package com.myecommerce.ssbackend.Support.DTO;

import com.myecommerce.ssbackend.Support.Taglia;
import com.myecommerce.ssbackend.Support.TipoMaglia;
import jakarta.validation.constraints.NotNull;
import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link com.myecommerce.ssbackend.Entity.Stockmaglia}
 */
@Value
public class StockmagliaDto implements Serializable {
    Integer id;
    @NotNull
    Integer quantita;
    Taglia taglia;
    TipoMaglia tipo;
    MagliaDto idMaglia;
}//StockmagliaDto
