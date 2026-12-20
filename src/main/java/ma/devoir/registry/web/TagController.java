package ma.devoir.registry.web;

import ma.devoir.registry.dto.*;
import ma.devoir.registry.service.ModelService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tags")
public class TagController {
    private final ModelService models;

    public TagController(ModelService models) {
        this.models = models;
    }

    @GetMapping
    ListResponse<String> list(@RequestParam(defaultValue = "1") int page,
                              @RequestParam(defaultValue = "20") int limit) {
        return models.tags(page, limit);
    }

    @GetMapping("/{tag}/models")
    ListResponse<ModelPreview> models(@PathVariable String tag,
                                      @RequestParam(defaultValue = "1") int page,
                                      @RequestParam(defaultValue = "20") int limit) {
        return models.listByTag(tag, page, limit);
    }
}