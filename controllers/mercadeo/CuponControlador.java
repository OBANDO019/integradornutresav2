package com.sazon.mercadeo.controllers;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sazon.mercadeo.models.Cupon;
import com.sazon.mercadeo.services.CuponServicio;

@RestController
@RequestMapping("/api/cupones")
public class CuponControlador {

    private final CuponServicio cuponServicio;

    public CuponControlador(CuponServicio cuponServicio) {
        this.cuponServicio = cuponServicio;
    }

    @PostMapping
    public ResponseEntity<Cupon> crear(
            @RequestParam UUID idCampania,
            @RequestBody Cupon datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cuponServicio.guardar(idCampania, datos));
    }

    @GetMapping
    public List<Cupon> listar() {
        return cuponServicio.listar();
    }

    @GetMapping("/{id}")
    public Cupon buscarPorId(@PathVariable UUID id) {
        return cuponServicio.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Cupon actualizar(@PathVariable UUID id, @RequestBody Cupon datos) {
        return cuponServicio.actualizar(id, datos);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        cuponServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar/codigo")
    public Cupon buscarPorCodigo(@RequestParam String codigo) {
        return cuponServicio.buscarPorCodigo(codigo);
    }

    @GetMapping("/buscar/campania")
    public List<Cupon> buscarPorCampania(@RequestParam UUID idCampania) {
        return cuponServicio.buscarPorCampania(idCampania);
    }

    @GetMapping("/buscar/fecha-vencimiento")
    public List<Cupon> buscarPorFechaVencimientoAfter(@RequestParam LocalDate fecha) {
        return cuponServicio.buscarPorFechaVencimientoAfter(fecha);
    }
}
