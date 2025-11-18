package com.example.parcial.service;

import com.example.parcial.dto.ClinicaDTO;
import com.example.parcial.entity.Clinica;
import com.example.parcial.repository.ClinicaRepository;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClinicaService {

    private final ClinicaRepository repository;
    private final ModelMapper mapper;

    
    public ClinicaDTO crear(ClinicaDTO dto) {
        Clinica entity = mapper.map(dto, Clinica.class);
        return mapper.map(repository.save(entity), ClinicaDTO.class);
    }

    
    public List<ClinicaDTO> listar() {
        return repository.findAll()
                .stream()
                .map(c -> mapper.map(c, ClinicaDTO.class))
                .toList();
    }

    
    public ClinicaDTO buscar(Long id) {
        return repository.findById(id)
                .map(c -> mapper.map(c, ClinicaDTO.class))
                .orElse(null);
    }

    
    public ClinicaDTO actualizar(Long id, ClinicaDTO dto) {
        Clinica c = repository.findById(id).orElseThrow();
        c.setNombre(dto.getNombre());
        c.setDireccion(dto.getDireccion());
        c.setTelefono(dto.getTelefono());
        return mapper.map(repository.save(c), ClinicaDTO.class);
    }

    
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
