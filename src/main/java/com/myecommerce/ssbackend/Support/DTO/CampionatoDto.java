package com.myecommerce.ssbackend.Support.DTO;

import com.myecommerce.ssbackend.Entity.Campionato;
import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link Campionato}
 */
@Value
public class CampionatoDto implements Serializable {
    Integer id;
    String nome;
    String img;
}//CampionatoDto
