package com.qwerty.pannes.repository;

import com.qwerty.pannes.model.Intervention;
import com.qwerty.pannes.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface InterventionRepository extends JpaRepository<Intervention, Long> {

    List<Intervention> findByPanneIdOrderByDateInterventionAsc(Long panneId);
    void deleteByPanneId(Long panneId);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("update Intervention i set i.auteur = :nouveau where i.auteur.id = :ancien")
    int reattribuerAuteur(@Param("ancien") Long ancien, @Param("nouveau") Utilisateur nouveau);
}
