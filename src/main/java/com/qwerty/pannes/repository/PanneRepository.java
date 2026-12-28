package com.qwerty.pannes.repository;

import com.qwerty.pannes.model.Panne;
import com.qwerty.pannes.model.Statut;
import com.qwerty.pannes.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PanneRepository extends JpaRepository<Panne, Long>, JpaSpecificationExecutor<Panne> {

    List<Panne> findBySignaleurIdOrderByDateSignalementDesc(Long signaleurId);

    List<Panne> findByResponsableIdOrderByDateSignalementDesc(Long responsableId);

    long countBySignaleurId(Long signaleurId);

    long countByResponsableId(Long responsableId);

    long countByResponsableIdAndStatut(Long responsableId, Statut statut);

    /** Pannes liées au compte (signalées ou prises en charge) dont le statut n'est pas {@code statut}. */
    @Query("select count(p) from Panne p where (p.signaleur.id = :id or p.responsable.id = :id) and p.statut <> :statut")
    long compterLieesAvecStatutDifferent(@Param("id") Long id, @Param("statut") Statut statut);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("update Panne p set p.signaleur = :nouveau where p.signaleur.id = :ancien")
    int reattribuerSignaleur(@Param("ancien") Long ancien, @Param("nouveau") Utilisateur nouveau);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("update Panne p set p.responsable = :nouveau where p.responsable.id = :ancien")
    int reattribuerResponsable(@Param("ancien") Long ancien, @Param("nouveau") Utilisateur nouveau);
}