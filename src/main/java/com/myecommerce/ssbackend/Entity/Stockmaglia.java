package com.myecommerce.ssbackend.Entity;

import com.myecommerce.ssbackend.Support.Taglia;
import com.myecommerce.ssbackend.Support.TipoMaglia;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "stockmaglia")
public class Stockmaglia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @NotNull
    @Column(name = "quantita", nullable = false)
    private Integer quantita;

    @Enumerated(EnumType.STRING)
    @Column(name = "taglia")
    private Taglia taglia;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false)
    private TipoMaglia tipo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_maglia")
    private Maglia idMaglia;

}//StockMaglia