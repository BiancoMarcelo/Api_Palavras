package com.buscapalavras.Api_Palavras.controller;

import com.buscapalavras.Api_Palavras.dto.EtiquetaDTO;
import com.buscapalavras.Api_Palavras.model.Etiqueta;
import com.buscapalavras.Api_Palavras.model.Palavra;
import com.buscapalavras.Api_Palavras.repository.EtiquetaRepository;
import com.buscapalavras.Api_Palavras.service.EtiquetaService;
import com.buscapalavras.Api_Palavras.service.PalavraService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/etiquetas")
@CrossOrigin(origins = "http://localhost:4200")
public class EtiquetaController {


    private final PalavraService palavraService;
    private final EtiquetaService etiquetaService;
    private final EtiquetaRepository etiquetaRepository;

    public EtiquetaController(PalavraService palavraService, EtiquetaService etiquetaService, EtiquetaRepository etiquetaRepository) {
        this.palavraService = palavraService;
        this.etiquetaService = etiquetaService;
        this.etiquetaRepository = etiquetaRepository;
    }

    @Autowired
    private ModelMapper mapper; 

    @GetMapping
    public List<EtiquetaDTO> listarEtiquetas() {
        List<Etiqueta> etiquetas = etiquetaRepository.findAll();
        return etiquetas.stream()
                .map(etiqueta -> new ModelMapper().map(etiqueta, EtiquetaDTO.class))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public EtiquetaDTO listarPalavraPorId(@PathVariable Long id) {
        Optional<Etiqueta> etiqueta = etiquetaRepository.findById(id);
        if (etiqueta.isEmpty()){
            throw new RuntimeException("Etiqueta de id " + id + " não encontrado!");
        }
        EtiquetaDTO dto = new ModelMapper().map(etiqueta.get(),EtiquetaDTO.class);
        return new ModelMapper().map(etiqueta, EtiquetaDTO.class);
    }

    @PostMapping
    public Etiqueta criarEtiqueta(@RequestBody EtiquetaDTO dto) {
        Etiqueta etiqueta = new Etiqueta();
        etiqueta.setNome(dto.getNome());
        etiqueta.setPalavras(
                dto.getPalavras().stream()
                        .map(termo -> {
                            Palavra palavra = new Palavra();
                            palavra.setTermo(termo);
                            return palavra;
                        })
                        .collect(Collectors.toSet())
        );
        return etiquetaService.salvar(etiqueta);
    }

    @DeleteMapping("/{id}")
    public void deletarEtiqueta(@PathVariable Long id) {
        etiquetaRepository.findById(id).ifPresent(p -> {
            p.getPalavras().clear();
            etiquetaRepository.save(p);
            etiquetaRepository.delete(p);
        });
    }

    @GetMapping("/por-palavra/{nome}")
    public List<Etiqueta> getEtiquetasPorPalavra(@PathVariable String nome) {
        return etiquetaRepository.encontrarPorPalavra(nome);
    }

    @PutMapping("/{id}")
    public void atualizarEtiqueta(@PathVariable Long id, @RequestBody Etiqueta etiquetaAtualizada) {
        etiquetaService.atualizarEtiqueta(id, etiquetaAtualizada);
    }
}
