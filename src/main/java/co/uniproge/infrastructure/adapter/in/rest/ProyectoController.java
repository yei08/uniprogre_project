package co.uniproge.infrastructure.adapter.in.rest;

import co.uniproge.application.dto.ProyectoRequest;
import co.uniproge.application.dto.ProyectoResponse;
import co.uniproge.application.port.input.ProyectoUseCase;
import co.uniproge.domain.model.EstadoProyecto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/proyectos")
public class ProyectoController {

    private final ProyectoUseCase proyectoUseCase;

    public ProyectoController(ProyectoUseCase proyectoUseCase) {
        this.proyectoUseCase = proyectoUseCase;
    }

    @PostMapping
    public ResponseEntity<ProyectoResponse> crear(@Valid @RequestBody ProyectoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(proyectoUseCase.crear(request));
    }

    @GetMapping
    public ResponseEntity<List<ProyectoResponse>> listar(@RequestParam(required = false) EstadoProyecto estado) {
        return ResponseEntity.ok(estado == null ? proyectoUseCase.listar() : proyectoUseCase.listarPorEstado(estado));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProyectoResponse> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(proyectoUseCase.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProyectoResponse> actualizar(@PathVariable UUID id, @Valid @RequestBody ProyectoRequest request) {
        return ResponseEntity.ok(proyectoUseCase.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        proyectoUseCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{proyectoId}/investigadores/{investigadorId}")
    public ResponseEntity<ProyectoResponse> asignarInvestigador(@PathVariable UUID proyectoId,
                                                                @PathVariable UUID investigadorId) {
        return ResponseEntity.ok(proyectoUseCase.asignarInvestigador(proyectoId, investigadorId));
    }
}