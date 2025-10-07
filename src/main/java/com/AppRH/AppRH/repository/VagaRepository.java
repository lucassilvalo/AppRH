package com.AppRH.AppRH.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import com.AppRH.AppRH.model.Vaga;

import java.util.List;


public interface VagaRepository extends  CrudRepository<Vaga, String>{
    Vaga findByCodigo(long codigo);
    List<Vaga>  findByNome(String nome);
}
