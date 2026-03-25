package com.buscapalavras.Api_Palavras.controller;

import com.buscapalavras.Api_Palavras.dto.PalavraDTO;
import com.buscapalavras.Api_Palavras.model.Palavra;
import com.buscapalavras.Api_Palavras.repository.PalavraRepository;
import com.buscapalavras.Api_Palavras.service.EtiquetaService;
import com.buscapalavras.Api_Palavras.service.PalavraService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/palavras")
@CrossOrigin(origins = "http://localhost:4200")
public class PalavraController {

    private final PalavraService palavraService;
    private final EtiquetaService etiquetaService;
    private final PalavraRepository palavraRepository;


    public PalavraController(PalavraService palavraService, EtiquetaService etiquetaService, PalavraRepository palavraRepository) {
        this.palavraService = palavraService;
        this.etiquetaService = etiquetaService;
        this.palavraRepository = palavraRepository;
    }

    @Autowired
    private ModelMapper mapper;

    @GetMapping
    public List<PalavraDTO> listarPalavras() {
        List<Palavra> palavras =palavraRepository.findAll();
        return palavras.stream()
                .map(palavra -> new ModelMapper().map(palavra,PalavraDTO.class))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public PalavraDTO listarPalavraPorId(@PathVariable Long id) {
        Optional<Palavra> palavra = palavraRepository.findById(id);
        if (palavra.isEmpty()){
            throw new RuntimeException("Produto de id " + id + " não encontrado!");
        }
        PalavraDTO dto = new ModelMapper().map(palavra.get(),PalavraDTO.class);
        return mapper.map(palavra, PalavraDTO.class);
    }

    @PostMapping
    public PalavraDTO criarPalavra(@RequestBody PalavraDTO palavraDTO) {
        palavraDTO.setId(null);
        Palavra palavra = mapper.map(palavraDTO, Palavra.class);
        palavra = palavraRepository.save(palavra);
        palavraDTO.setId(palavra.getId());
        return palavraDTO;
    }

    @DeleteMapping("/{id}")
    public void deletarPalavra(@PathVariable Long id) {
        palavraService.deletarPalavra(id);
    }

    @PutMapping("/{palavraId}/etiquetas/{etiquetaId}")
    public PalavraDTO adicionarEtiqueta(@PathVariable Long palavraId,
                                     @PathVariable Long etiquetaId) {
        Palavra adicionandoEtiqueta = palavraService.adicionarEtiqueta(palavraId, etiquetaId);
        return mapper.map(adicionandoEtiqueta, PalavraDTO.class);
    }

    @GetMapping("/por-etiqueta/{nome}")
    public List<Palavra> getPalavrasPorEtiqueta(@PathVariable String nome) {
        return palavraRepository.encontrarPorEtiqueta(nome);
    }

    @PutMapping("/{id}")
    public void atualizarPalavra(@PathVariable Long id, @RequestBody Palavra palavraAtualizada) {
        palavraService.atualizarPalavra(id, palavraAtualizada);
    }


}
