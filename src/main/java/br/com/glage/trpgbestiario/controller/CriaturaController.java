package br.com.glage.trpgbestiario.controller;

import br.com.glage.trpgbestiario.controller.dto.CriaturaDTO;
import br.com.glage.trpgbestiario.controller.mapper.CriaturaMapper;
import br.com.glage.trpgbestiario.model.Criatura;
import br.com.glage.trpgbestiario.service.CriaturaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/criaturas")
public class CriaturaController {

    private final CriaturaService criaturaService;
    private final CriaturaMapper criaturaMapper;

    @PostMapping
    public ResponseEntity<?> salvar(@RequestBody CriaturaDTO dto) {
        Criatura criatura = criaturaMapper.toEntity(dto);

        criaturaService.salvar(criatura);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/batch")
    public ResponseEntity<?> salvarBatch(@RequestBody List<CriaturaDTO> dtos) {
        dtos.forEach(criaturaDTO -> criaturaService.salvar(criaturaMapper.toEntity(criaturaDTO)));
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{nome}")
    public ResponseEntity<?> buscarPorNome(@PathVariable String nome) {
        return criaturaService.buscarPorNome(nome)
                .map(criatura -> {
                    CriaturaDTO dto = criaturaMapper.toDTO(criatura);
                    return ResponseEntity.ok(dto);
                }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<?> listar() {
        List<Criatura> criaturas = criaturaService.listarCriaturas();
        List<CriaturaDTO> criaturaDTOS = criaturas
                .stream()
                .map(criaturaMapper::toDTO)
                .toList();

        return ResponseEntity.ok(criaturaDTOS);
    }
}

