package com.location.gestion_immeubles.repository;

import com.location.gestion_immeubles.entity.Immeuble;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImmeubleRepository extends JpaRepository<Immeuble, Long> {

}
