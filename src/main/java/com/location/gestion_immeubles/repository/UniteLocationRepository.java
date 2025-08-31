package com.location.gestion_immeubles.repository;

import com.location.gestion_immeubles.entity.UniteLocation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UniteLocationRepository extends JpaRepository<UniteLocation, Long> {
        List<UniteLocation> findByImmeubleId(Long id);
        List<UniteLocation> findByPieces(Integer pieces);

}

