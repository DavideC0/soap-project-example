package com.example.soap.repository;

import com.example.soap.entity.PolizzaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PolizzaRepository extends JpaRepository<PolizzaEntity, Integer> {
}
