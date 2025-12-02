package com.example.demo.service;


import com.example.demo.entities.Cita;
import com.example.demo.repository.CitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CitaService {

    @Autowired
    private CitaRepository citaRepository;

    public Optional<Cita> getCita(Long id){
        return citaRepository.findById(id);
    }

    public void saveOrUpdate(Cita cita){
        citaRepository.save(cita);
    }

    public void delete(Long id){
        citaRepository.deleteById(id);
    }
}
