package com.myecommerce.ssbackend.Repository;

import com.myecommerce.ssbackend.Entity.Maglia;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MagliaRepository extends JpaRepository<Maglia, Integer> {

    Page<Maglia> findAll(Pageable pageable);

    @Query("""
        SELECT DISTINCT m
        FROM Maglia m
        JOIN Stockmaglia s ON s.idMaglia.id = m.id
        WHERE s.quantita > 0
    """)
    List<Maglia> findMaglieWithStockGreaterThanZero();

    @Query("""
        SELECT DISTINCT m
        FROM Maglia m
        JOIN Stockmaglia s ON s.idMaglia.id = m.id
        WHERE s.quantita > 0
        AND m.squadra.idcampionato.id = :campionatoId
    """)
    List<Maglia> findByCampionatoWithStock(Integer campionatoId);

    @Query("""
        SELECT DISTINCT m
        FROM Maglia m
        JOIN Stockmaglia s ON s.idMaglia.id = m.id
        WHERE s.quantita > 0
        AND m.squadra.id = :squadraId
    """)
    List<Maglia> findBySquadraWithStock(Integer squadraId);

}//MagliaRepository
