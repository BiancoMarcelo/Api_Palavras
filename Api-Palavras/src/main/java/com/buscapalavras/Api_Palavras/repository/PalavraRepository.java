package com.buscapalavras.Api_Palavras.repository;


import com.buscapalavras.Api_Palavras.model.Palavra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PalavraRepository extends JpaRepository<Palavra, Long> {

    @Query("SELECT p FROM Palavra p JOIN p.etiquetas e WHERE e.nome = :nomeEtiqueta")
    List<Palavra> encontrarPorEtiqueta(@Param("nomeEtiqueta") String nomeEtiqueta);


}
