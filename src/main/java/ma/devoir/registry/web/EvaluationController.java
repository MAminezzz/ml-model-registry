package ma.devoir.registry.web;

import jakarta.validation.Valid;
import java.net.URI;
import ma.devoir.registry.dto.*;
import ma.devoir.registry.service.EvaluationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/evaluations")
public class EvaluationController {
    private final EvaluationService evaluations;

    public EvaluationController(EvaluationService evaluations) {
        this.evaluations = evaluations;
    }

    @GetMapping
    ListResponse<EvaluationResponse> list(@RequestParam(defaultValue = "1") int page,
                                          @RequestParam(defaultValue = "20") int limit) {
        return evaluations.list(page, limit);
    }

    @GetMapping("/{id}")
    EvaluationResponse get(@PathVariable String id) {
        return evaluations.get(id);
    }

    @PostMapping
    ResponseEntity<EvaluationResponse> create(@Valid @RequestBody EvaluationRequest body) {
        EvaluationResponse e = evaluations.create(body);
        return ResponseEntity.created(URI.create("/evaluations/" + e.id())).body(e);
    }

    @DeleteMapping("/{id}")
    IdResponse delete(@PathVariable String id) {
        return evaluations.delete(id);
    }
}