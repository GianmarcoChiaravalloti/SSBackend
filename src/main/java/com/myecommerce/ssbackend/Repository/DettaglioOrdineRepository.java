package com.myecommerce.ssbackend.Repository;

import com.myecommerce.ssbackend.Entity.DettaglioOrdine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DettaglioOrdineRepository extends JpaRepository<DettaglioOrdine, Integer> {

    List<DettaglioOrdine> findByOrdineId(Integer ordineId);

}//DettaglioOrdineRepository
