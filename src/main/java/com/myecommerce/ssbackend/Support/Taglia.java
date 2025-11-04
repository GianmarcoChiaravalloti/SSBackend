package com.myecommerce.ssbackend.Support;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum Taglia {

    XS("Extra Small"),
    S("Small"),
    M("Medium"),
    L("Large"),
    XL("Extra Large"),
    XXL("Double Extra Large"),
    XXXL("Triple Extra Large");

    private String descrizione;

    public String getDescrizione() {
        return descrizione;
    }

}//Taglia
