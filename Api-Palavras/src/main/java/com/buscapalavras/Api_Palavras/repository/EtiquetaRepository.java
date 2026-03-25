package com.buscapalavras.Api_Palavras.repository;


import com.buscapalavras.Api_Palavras.model.Etiqueta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EtiquetaRepository extends JpaRepository<Etiqueta, Long> {

    @Query("SELECT e FROM Etiqueta e JOIN e.palavras p WHERE p.termo = :termoPalavra")
    List<Etiqueta> encontrarPorPalavra(@Param("termoPalavra")String termoPalavra);


}
