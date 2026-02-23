package com.practica01.service.impl;

import com.practica01.domain.Arbol;
import com.practica01.repository.ArbolRepository;
import com.practica01.service.ArbolService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ArbolServiceImpl implements ArbolService {

    @Autowired
    private ArbolRepository arbolRepository;

    @Override
    public List<Arbol> getArboles() {
        return arbolRepository.findAll();
    }

    @Override
    public void save(Arbol arbol) {
        arbolRepository.save(arbol);
    }

    @Override
    public void delete(Arbol arbol) {
        arbolRepository.delete(arbol);
    }

    @Override
    public Arbol getArbol(Arbol arbol) {
        return arbolRepository.findById(arbol.getIdArbol()).orElse(null);
    }
}