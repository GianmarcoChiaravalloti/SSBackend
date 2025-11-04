package com.myecommerce.ssbackend.Support.DTO;

import lombok.Value;

import java.io.Serializable;
import java.util.List;

@Value
public class OrdineRequestDto implements Serializable {

    private String utenteId;
    private List<DettaglioOrdineDto> dettagli;

}//OrdineRequestDto
