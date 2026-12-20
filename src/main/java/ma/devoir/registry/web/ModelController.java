package ma.devoir.registry.web;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.validation.Valid;
import java.net.URI;
import ma.devoir.registry.dto.*;
import ma.devoir.registry.service.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/models")
public class ModelController {
    private final ModelService models;
    private final EvaluationService evaluations;

    public ModelController(ModelService models, EvaluationService evaluations) {
        this.models = models;
        this.evaluations = evaluations;
    }

    @GetMapping
    ListResponse<ModelPreview> list(@RequestParam(defaultValue = "1") int page,
                                    @RequestParam(defaultValue = "20") int limit) {
        return models.list(page, limit);
    }

    @GetMapping("/{id}")
    ModelFull get(@PathVariable String id) {
        return models.get(id);
    }

    @PostMapping
    ResponseEntity<ModelFull> create(@Valid @RequestBody ModelRequest body) {
        ModelFull model = models.create(body);
        return ResponseEntity.created(URI.create("/models/" + model.id())).body(model);
    }

    @PatchMapping("/{id}")
    ModelFull update(@PathVariable String id, @RequestBody JsonNode patch) {
        return models.update(id, patch);
    }

    @DeleteMapping("/{id}")
    IdResponse delete(@PathVariable String id) {
        return models.delete(id);
    }

    @GetMapping("/{id}/evaluations")
    ListResponse<EvaluationResponse> evaluations(@PathVariable String id,
                                                 @RequestParam(defaultValue = "1") int page,
                                                 @RequestParam(defaultValue = "20") int limit) {
        return evaluations.listByModel(id, page, limit);
    }
}