package com.myecommerce.ssbackend.Repository;

import com.myecommerce.ssbackend.Entity.Ordine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrdineRepository extends JpaRepository<Ordine, Integer> {

    List<Ordine> findByIdUtente_IdOrderByDataDesc(String userID);

}//OrdineRepository
