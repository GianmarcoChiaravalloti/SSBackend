package com.myecommerce.ssbackend.Repository;

import com.myecommerce.ssbackend.Entity.Utente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UtenteRepository extends JpaRepository<Utente, String> {
}//UtenteRepository
