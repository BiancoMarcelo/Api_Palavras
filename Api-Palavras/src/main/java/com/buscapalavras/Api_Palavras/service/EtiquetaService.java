package com.buscapalavras.Api_Palavras.service;

import com.buscapalavras.Api_Palavras.model.Etiqueta;
import com.buscapalavras.Api_Palavras.model.Palavra;
import com.buscapalavras.Api_Palavras.repository.EtiquetaRepository;
import com.buscapalavras.Api_Palavras.repository.PalavraRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EtiquetaService {

    private final PalavraRepository palavraRepository;
    private final EtiquetaRepository etiquetaRepository;

    public EtiquetaService(PalavraRepository palavraRepository, EtiquetaRepository etiquetaRepository) {
        this.palavraRepository = palavraRepository;
        this.etiquetaRepository = etiquetaRepository;
    }

    public Etiqueta salvar (Etiqueta etiqueta) {
        return etiquetaRepository.save(etiqueta);
    }

    public List<Etiqueta> listarTodasEtiquetas () {
        return etiquetaRepository.findAll();
    }

    public Optional<Etiqueta> listarEtiquetaPorId (Long id) {
        return etiquetaRepository.findById(id);
    }

    public void deletarEtiqueta (Long id) {
        etiquetaRepository.deleteById(id);
    }

    public Palavra associarPalavra (Long palavraId, Long etiquetaId) { //adiciona uma etiqueta na palavra e uma palavra na etiqueta
        Palavra palavra = palavraRepository.findById(palavraId)
                .orElseThrow(() -> new RuntimeException("Palavra não encontrada"));

        Etiqueta etiqueta = etiquetaRepository.findById(etiquetaId)
                .orElseThrow(() -> new RuntimeException("Etiqueta não encontrada"));

        palavra.getEtiquetas().add(etiqueta);
        etiqueta.getPalavras().add(palavra);

        etiquetaRepository.save(etiqueta);
        return palavraRepository.save(palavra);
    }

    public void atualizarEtiqueta(Long id, Etiqueta etiquetaAtualizada) {
        etiquetaRepository.findById(id).ifPresent(p -> {
            p.setNome(etiquetaAtualizada.getNome());
            p.setPalavras(etiquetaAtualizada.getPalavras());
            etiquetaRepository.save(p);
        });
    }
}
