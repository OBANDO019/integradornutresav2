package com.sazon.mercadeo.repositories;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sazon.mercadeo.models.Cupon;

public interface CuponRepository extends JpaRepository<Cupon, UUID> {

    Optional<Cupon> findByCodigo(String codigo);

    List<Cupon> findByCampaña_Id(UUID idCampania);

    List<Cupon> findByFechaVencimientoAfter(LocalDate fecha);

    boolean existsByCodigoAndCampaña_Id(String codigo, UUID idCampania);

    boolean existsByCodigoAndCampaña_IdAndIdNot(String codigo, UUID idCampania, UUID id);
}
