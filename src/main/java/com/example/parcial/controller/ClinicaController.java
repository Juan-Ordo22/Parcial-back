package com.example.parcial.controller;



import com.example.parcial.dto.ClinicaDTO;
import com.example.parcial.service.ClinicaService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clinicas")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ClinicaController {

    private final ClinicaService service;

    @PostMapping
    public ClinicaDTO crear(@RequestBody ClinicaDTO dto) {
        return service.crear(dto);
    }

    @GetMapping
    public List<ClinicaDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ClinicaDTO buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PutMapping("/{id}")
    public ClinicaDTO actualizar(@PathVariable Long id, @RequestBody ClinicaDTO dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}