package ma.devoir.registry.service;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.List;
import java.util.Locale;
import ma.devoir.registry.domain.MlModel;
import ma.devoir.registry.dto.*;
import ma.devoir.registry.error.ApiException;
import ma.devoir.registry.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ModelService {
    private final ModelRepository models;
    private final UserRepository users;
    private final EvaluationRepository evaluations;
    private final UserService userService;
    private final PatchMerger merger;

    public ModelService(ModelRepository models, UserRepository users, EvaluationRepository evaluations,
                        UserService userService, PatchMerger merger) {
        this.models = models;
        this.users = users;
        this.evaluations = evaluations;
        this.userService = userService;
        this.merger = merger;
    }

    MlModel find(String id) {
        return models.findById(Checks.id(id))
                .orElseThrow(() -> ApiException.notFound("Modèle introuvable"));
    }

    public ListResponse<ModelPreview> list(int page, int limit) {
        return ListResponse.of(models.findAll(Checks.page(page, limit, "publishDate")), ModelPreview::of);
    }

    public ListResponse<ModelPreview> listByUser(String userId, int page, int limit) {
        var user = userService.find(userId);
        return ListResponse.of(models.findByOwnerId(user.id, Checks.page(page, limit, "publishDate")),
                ModelPreview::of);
    }

    public ListResponse<ModelPreview> listByTag(String tag, int page, int limit) {
        if (!tag.matches("^[A-Za-z0-9_-]{1,30}$")) {
            throw ApiException.badParam("tag invalide");
        }
        return ListResponse.of(models.findByTag(tag.toLowerCase(Locale.ROOT),
                Checks.page(page, limit, "publishDate")), ModelPreview::of);
    }

    public ListResponse<String> tags(int page, int limit) {
        return ListResponse.of(models.findAllTags(Checks.page(page, limit)), t -> t);
    }

    public ModelFull get(String id) {
        return ModelFull.of(find(id));
    }

    public ModelFull create(ModelRequest r) {
        MlModel m = new MlModel();
        m.owner = users.findById(r.owner())
                .orElseThrow(() -> ApiException.badBody("owner : utilisateur inexistant"));
        apply(m, r);
        m.downloads = 0; // valeur initiale imposée par le sujet
        return ModelFull.of(models.save(m));
    }

    public ModelFull update(String id, JsonNode patch) {
        MlModel m = find(id);
        ModelRequest current = new ModelRequest(m.name, m.description, m.framework, m.modelVersion,
                m.artifactUrl, m.downloads, List.copyOf(m.tags), m.owner.id);
        apply(m, merger.merge(current, patch, ModelRequest.class, "owner"));
        return ModelFull.of(m);
    }

    public IdResponse delete(String id) {
        MlModel m = find(id);
        evaluations.deleteAll(evaluations.findByModelId(m.id));
        models.delete(m);
        return new IdResponse(m.id);
    }

    private void apply(MlModel m, ModelRequest r) {
        m.name = r.name();
        m.description = r.description();
        m.framework = r.framework();
        m.modelVersion = r.version();
        m.artifactUrl = r.artifactUrl();
        m.downloads = r.downloads() == null ? 0 : r.downloads();
        m.tags.clear();
        if (r.tags() != null) {
            r.tags().forEach(t -> m.tags.add(t.toLowerCase(Locale.ROOT)));
        }
    }
}