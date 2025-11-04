package com.myecommerce.ssbackend.Repository;

import com.myecommerce.ssbackend.Entity.Stockmaglia;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StockmagliaRepository extends JpaRepository<Stockmaglia, Integer> {

    List<Stockmaglia> findByIdMaglia_Id(Integer magliaId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Stockmaglia> findById(Integer id);

    @Modifying
    @Query("""
        UPDATE Stockmaglia s
        SET s.quantita = s.quantita - :quantita
        WHERE s.id = :stockId
          AND s.quantita >= :quantita
    """)
    int decrementaQuantita(@Param("stockId") Integer stockId, @Param("quantita") int quantita);

    @Modifying
    @Query("""
        UPDATE Stockmaglia s
        SET s.quantita = s.quantita + :quantita
        WHERE s.id = :stockId
    """)
    int incrementaQuantita(@Param("stockId") Integer stockId, @Param("quantita") int quantita);

}//StockmagliaRepository
