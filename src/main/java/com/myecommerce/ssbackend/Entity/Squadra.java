package com.myecommerce.ssbackend.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "squadra")
public class Squadra {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "nome", length = Integer.MAX_VALUE)
    private String nome;

    @Column(name = "img", length = Integer.MAX_VALUE)
    private String img;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idcampionato")
    private Campionato idcampionato;

}//Squadra