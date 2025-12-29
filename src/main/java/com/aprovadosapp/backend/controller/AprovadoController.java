package com.aprovadosapp.backend.controller;

import com.aprovadosapp.backend.model.Aprovado;
import com.aprovadosapp.backend.service.AprovadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/aprovados")
public class AprovadoController {

    @Autowired
    private AprovadoService aprovadoService;

    // Diretório para salvar as imagens
    private static final String UPLOAD_DIR = "uploads/";

    @GetMapping
    public List<Aprovado> getAllAprovados() {
        return aprovadoService.findAll();
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Aprovado> createAprovado(
            @RequestParam("nome") String nome,
            @RequestParam("email") String email,
            @RequestParam("telefone") String telefone,
            @RequestParam("concursosAprovados") String concursosAprovados,
            @RequestParam(value = "imagem", required = false) MultipartFile imagem) {

        try {
            Aprovado aprovado = new Aprovado();
            aprovado.setNome(nome);
            aprovado.setEmail(email);
            aprovado.setTelefone(telefone);
            aprovado.setConcursosAprovados(concursosAprovados);

            if (imagem != null && !imagem.isEmpty()) {
                String fileName = saveImage(imagem);
                aprovado.setImagem(fileName);
            }

            Aprovado novoAprovado = aprovadoService.save(aprovado);
            return new ResponseEntity<>(novoAprovado, HttpStatus.CREATED);

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    private String saveImage(MultipartFile file) throws IOException {
        Path uploadPath = Paths.get(UPLOAD_DIR);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // Gera um nome único para o arquivo
        String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
        Path filePath = uploadPath.resolve(fileName);
        Files.copy(file.getInputStream(), filePath);

        return filePath.toString();
    }
}
