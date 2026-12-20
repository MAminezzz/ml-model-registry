package ma.devoir.registry.web;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.validation.Valid;
import java.net.URI;
import ma.devoir.registry.dto.*;
import ma.devoir.registry.service.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService users;
    private final ModelService models;
    private final EvaluationService evaluations;

    public UserController(UserService users, ModelService models, EvaluationService evaluations) {
        this.users = users;
        this.models = models;
        this.evaluations = evaluations;
    }

    @GetMapping
    ListResponse<UserPreview> list(@RequestParam(defaultValue = "1") int page,
                                   @RequestParam(defaultValue = "20") int limit) {
        return users.list(page, limit);
    }

    @GetMapping("/{id}")
    UserFull get(@PathVariable String id) {
        return users.get(id);
    }

    @PostMapping
    ResponseEntity<UserFull> create(@Valid @RequestBody UserRequest body) {
        UserFull user = users.create(body);
        return ResponseEntity.created(URI.create("/users/" + user.id())).body(user);
    }

    @PatchMapping("/{id}")
    UserFull update(@PathVariable String id, @RequestBody JsonNode patch) {
        return users.update(id, patch);
    }

    @DeleteMapping("/{id}")
    IdResponse delete(@PathVariable String id) {
        return users.delete(id);
    }

    @GetMapping("/{id}/models")
    ListResponse<ModelPreview> models(@PathVariable String id,
                                      @RequestParam(defaultValue = "1") int page,
                                      @RequestParam(defaultValue = "20") int limit) {
        return models.listByUser(id, page, limit);
    }

    @GetMapping("/{id}/evaluations")
    ListResponse<EvaluationResponse> evaluations(@PathVariable String id,
                                                 @RequestParam(defaultValue = "1") int page,
                                                 @RequestParam(defaultValue = "20") int limit) {
        return evaluations.listByUser(id, page, limit);
    }
}