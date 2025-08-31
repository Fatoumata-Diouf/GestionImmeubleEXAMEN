package com.location.gestion_immeubles.service;

import com.location.gestion_immeubles.entity.UniteLocation;

import java.util.List;

public interface UniteLocationService {
    List<UniteLocation> getAllUnites();
    List<UniteLocation> getUnitesByImmeubleId(Long id);
    UniteLocation getUniteById(Long UniteId);
    UniteLocation saveUnite(UniteLocation uniteLocation);
    void deleteUnite(Long UniteId);
}
