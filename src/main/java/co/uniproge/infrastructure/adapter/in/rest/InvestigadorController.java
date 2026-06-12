package co.uniproge.infrastructure.adapter.in.rest;

import co.uniproge.application.dto.InvestigadorRequest;
import co.uniproge.application.dto.InvestigadorResponse;
import co.uniproge.application.port.input.InvestigadorUseCase;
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
@RequestMapping("/api/v1/investigadores")
public class InvestigadorController {

    private final InvestigadorUseCase investigadorUseCase;

    public InvestigadorController(InvestigadorUseCase investigadorUseCase) {
        this.investigadorUseCase = investigadorUseCase;
    }

    @PostMapping
    public ResponseEntity<InvestigadorResponse> crear(@Valid @RequestBody InvestigadorRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(investigadorUseCase.crear(request));
    }

    @GetMapping
    public ResponseEntity<List<InvestigadorResponse>> listar() {
        return ResponseEntity.ok(investigadorUseCase.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InvestigadorResponse> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(investigadorUseCase.buscarPorId(id));
    }
}