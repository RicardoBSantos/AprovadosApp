package com.aprovadosapp.backend.service;

import com.aprovadosapp.backend.model.Aprovado;
import com.aprovadosapp.backend.repository.AprovadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class AprovadoService {

    @Autowired
    private AprovadoRepository aprovadoRepository;

    @Transactional
    public Aprovado save(Aprovado aprovado) {
        return aprovadoRepository.save(aprovado);
    }

    public List<Aprovado> findAll() {
        return aprovadoRepository.findAll();
    }

    public Optional<Aprovado> findById(Long id) {
        return aprovadoRepository.findById(id);
    }
}
