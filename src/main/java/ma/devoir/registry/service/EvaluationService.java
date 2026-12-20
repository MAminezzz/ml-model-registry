package ma.devoir.registry.service;

import ma.devoir.registry.domain.Evaluation;
import ma.devoir.registry.dto.*;
import ma.devoir.registry.error.ApiException;
import ma.devoir.registry.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class EvaluationService {
    private final EvaluationRepository evaluations;
    private final UserRepository users;
    private final ModelRepository models;
    private final UserService userService;
    private final ModelService modelService;

    public EvaluationService(EvaluationRepository evaluations, UserRepository users, ModelRepository models,
                             UserService userService, ModelService modelService) {
        this.evaluations = evaluations;
        this.users = users;
        this.models = models;
        this.userService = userService;
        this.modelService = modelService;
    }

    public ListResponse<EvaluationResponse> list(int page, int limit) {
        return ListResponse.of(evaluations.findAll(Checks.page(page, limit, "publishDate")),
                EvaluationResponse::of);
    }

    public ListResponse<EvaluationResponse> listByModel(String modelId, int page, int limit) {
        var model = modelService.find(modelId);
        return ListResponse.of(evaluations.findByModelId(model.id, Checks.page(page, limit, "publishDate")),
                EvaluationResponse::of);
    }

    public ListResponse<EvaluationResponse> listByUser(String userId, int page, int limit) {
        var user = userService.find(userId);
        return ListResponse.of(evaluations.findByAuthorId(user.id, Checks.page(page, limit, "publishDate")),
                EvaluationResponse::of);
    }

    public EvaluationResponse get(String id) {
        return EvaluationResponse.of(find(id));
    }

    public EvaluationResponse create(EvaluationRequest r) {
        Evaluation e = new Evaluation();
        e.author = users.findById(r.author())
                .orElseThrow(() -> ApiException.badBody("author : utilisateur inexistant"));
        e.model = models.findById(r.model())
                .orElseThrow(() -> ApiException.badBody("model : modèle inexistant"));
        e.metric = r.metric();
        e.value = r.value();
        e.datasetName = r.datasetName();
        e.comment = r.comment();
        return EvaluationResponse.of(evaluations.save(e));
    }

    public IdResponse delete(String id) {
        Evaluation e = find(id);
        evaluations.delete(e);
        return new IdResponse(e.id);
    }

    private Evaluation find(String id) {
        return evaluations.findById(Checks.id(id))
                .orElseThrow(() -> ApiException.notFound("Évaluation introuvable"));
    }
}