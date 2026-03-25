package com.buscapalavras.Api_Palavras.service;


import com.buscapalavras.Api_Palavras.model.Etiqueta;
import com.buscapalavras.Api_Palavras.model.Palavra;
import com.buscapalavras.Api_Palavras.repository.EtiquetaRepository;
import com.buscapalavras.Api_Palavras.repository.PalavraRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PalavraService {

    private final PalavraRepository palavraRepository;
    private final EtiquetaRepository etiquetaRepository;

    public PalavraService(PalavraRepository palavraRepository, EtiquetaRepository etiquetaRepository) {
        this.palavraRepository = palavraRepository;
        this.etiquetaRepository = etiquetaRepository;
    }

    public Palavra salvar (Palavra palavra) {
        return palavraRepository.save(palavra);
    }

    public List<Palavra> listarTodasPalavras () {
        return palavraRepository.findAll();
    }

    public Optional<Palavra> listarPalavraPorId (Long id) {
        return palavraRepository.findById(id);
    }

    public void atualizarPalavra (Long id, Palavra palavraAtualizada) {
        palavraRepository.findById(id).ifPresent(p -> {
            p.setTermo(palavraAtualizada.getTermo());
            p.setEtiquetas(palavraAtualizada.getEtiquetas());
            palavraRepository.save(p);
        });
    }

    public void deletarPalavra (Long id) {
        palavraRepository.findById(id).ifPresent(p -> {
            p.getEtiquetas().clear();
            palavraRepository.save(p);
            palavraRepository.delete(p);
        });

    }

    @Transactional
    public Palavra adicionarEtiqueta (Long palavraId, Long etiquetaId) { //adiciona uma etiqueta na palavra e uma palavra na etiqueta
        Palavra palavra = palavraRepository.findById(palavraId)
                .orElseThrow(() -> new RuntimeException("Palavra não encontrada"));

        Etiqueta etiqueta = etiquetaRepository.findById(etiquetaId)
                .orElseThrow(() -> new RuntimeException("Etiqueta não encontrada"));

        palavra.getEtiquetas().add(etiqueta);
        etiqueta.getPalavras().add(palavra);

        etiquetaRepository.save(etiqueta);
        return palavraRepository.save(palavra);
    }
}
