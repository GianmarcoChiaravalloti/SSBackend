package com.myecommerce.ssbackend.Support.DTO;

import lombok.Value;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * DTO for {@link com.myecommerce.ssbackend.Entity.DettaglioOrdine}
 */
@Value
public class DettaglioOrdineDto implements Serializable {

    String nomeStampa;
    Integer stockmagliaId;
    BigDecimal prezzoUnitario;

}//DettaglioOrdineDto