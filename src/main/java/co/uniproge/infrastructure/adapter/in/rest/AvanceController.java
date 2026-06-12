package co.uniproge.infrastructure.adapter.in.rest;

import co.uniproge.application.dto.AvanceRequest;
import co.uniproge.application.dto.AvanceResponse;
import co.uniproge.application.port.input.AvanceUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/proyectos/{proyectoId}/avances")
public class AvanceController {

    private final AvanceUseCase avanceUseCase;

    public AvanceController(AvanceUseCase avanceUseCase) {
        this.avanceUseCase = avanceUseCase;
    }

    @PostMapping
    public ResponseEntity<AvanceResponse> registrar(@PathVariable UUID proyectoId,
                                                    @Valid @RequestBody AvanceRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(avanceUseCase.registrar(proyectoId, request));
    }

    @GetMapping
    public ResponseEntity<List<AvanceResponse>> listarPorProyecto(@PathVariable UUID proyectoId) {
        return ResponseEntity.ok(avanceUseCase.listarPorProyecto(proyectoId));
    }
}