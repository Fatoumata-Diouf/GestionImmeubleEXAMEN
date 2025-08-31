package com.location.gestion_immeubles.service;

import com.location.gestion_immeubles.entity.Immeuble;

import java.util.List;

public interface ImmeubleService {

    List<Immeuble> getAllImmeubles();

    Immeuble getImmeubleById(Long id);

    Immeuble saveImmeuble(Immeuble immeuble);

    void deleteImmeuble(Long id);
}
