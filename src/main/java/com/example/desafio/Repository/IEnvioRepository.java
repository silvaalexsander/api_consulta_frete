package com.example.desafio.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.desafio.Entities.EnvioModel;

public interface IEnvioRepository extends JpaRepository<EnvioModel, Integer> {
}
