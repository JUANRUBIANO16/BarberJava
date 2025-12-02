package com.example.demo.controller;


import com.example.demo.entities.Cita;
import com.example.demo.repository.CitaRepository;
import com.example.demo.service.CitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "api/v1/Cita")
public class CitaController {

    @Autowired
    private CitaService citaService;

    @GetMapping("/{citaId}")
    public Optional<Cita> getById(@PathVariable("citaId") Long citaId){
        return citaService.getCita(citaId);
    }

    @PostMapping
    public void saveOrUpdate(@RequestBody Cita cita){
        citaService.saveOrUpdate(cita);
    }

    @DeleteMapping("/{citaId}")
    public void delete(@PathVariable("citaId") Long citaId){
        citaService.delete(citaId);
    }
}
