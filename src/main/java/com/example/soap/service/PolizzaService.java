package com.example.soap.service;

import com.example.soap.dto.Polizza;
import com.example.soap.entity.PolizzaEntity;
import com.example.soap.mapper.PolizzaMapper;
import com.example.soap.repository.PolizzaRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class PolizzaService {

    @Autowired
    private PolizzaRepository polizzaRepository;

    @Autowired
    private PolizzaMapper polizzaMapper;

    public Polizza createPolizza(int idTipoPolizza, int idClasse, String cdIntestatario) {

        PolizzaEntity entity = new PolizzaEntity();

        entity.setIdTipoPolizza(idTipoPolizza);
        entity.setIdClasse(idClasse);
        entity.setCdIntestatario(cdIntestatario);
        entity.setIdStatoPolizza(4);
        entity.setCombinato();
        entity.setDtInizio(LocalDate.now());
        entity.setDtFine(entity.getDtInizio().plusYears(1));
        entity.setNote("Note Polizza");
        entity.setUtenteC("ASDFGHJK");
        entity.setValido(1);

        return polizzaMapper.toDto(polizzaRepository.save(entity));
    }


    public Polizza getPolizzaById(int idPolizza) {
        PolizzaEntity entity = polizzaRepository.findById(idPolizza).orElse(null);
        if (entity == null) {
            throw new RuntimeException("Polizza non trovata");
        }
        return polizzaMapper.toDto(entity);
    }

    public List<Polizza> getAll() {
        List<Polizza> result = new ArrayList<>();
        List<PolizzaEntity> entities = polizzaRepository.findAll();
        for (PolizzaEntity entity : entities) {
            result.add(polizzaMapper.toDto(entity));
        }
        return result;
    }

    public Polizza updatePolizza(Polizza polizza) {
        PolizzaEntity entity = polizzaMapper.toEntity(polizza);
        if (!polizzaRepository.existsById(entity.getIdPolizza())) {
            throw new RuntimeException("Polizza non trovata");
        }
        entity.setCombinato();
        return polizzaMapper.toDto(polizzaRepository.save(entity));
    }

    public boolean deletePolizza(int idPolizza) {
        if (polizzaRepository.existsById(idPolizza)) {
            polizzaRepository.deleteById(idPolizza);
            return true;
        } else {
            return false;
        }
    }
}
