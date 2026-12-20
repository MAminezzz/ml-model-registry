package ma.devoir.registry.service;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.Locale;
import ma.devoir.registry.domain.User;
import ma.devoir.registry.dto.*;
import ma.devoir.registry.error.ApiException;
import ma.devoir.registry.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserService {
    private final UserRepository users;
    private final ModelRepository models;
    private final EvaluationRepository evaluations;
    private final PatchMerger merger;

    public UserService(UserRepository users, ModelRepository models,
                       EvaluationRepository evaluations, PatchMerger merger) {
        this.users = users;
        this.models = models;
        this.evaluations = evaluations;
        this.merger = merger;
    }

    /** Utilisé aussi par les autres services. */
    User find(String id) {
        return users.findById(Checks.id(id))
                .orElseThrow(() -> ApiException.notFound("Utilisateur introuvable"));
    }

    public ListResponse<UserPreview> list(int page, int limit) {
        return ListResponse.of(users.findAll(Checks.page(page, limit, "registerDate")), UserPreview::of);
    }

    public UserFull get(String id) {
        return UserFull.of(find(id));
    }

    public UserFull create(UserRequest r) {
        String email = r.email().toLowerCase(Locale.ROOT);
        if (users.existsByEmail(email)) {
            throw new ApiException(HttpStatus.CONFLICT, "BODY_NOT_VALID", "email déjà utilisé");
        }
        User u = new User();
        u.email = email;
        apply(u, r);
        return UserFull.of(users.save(u));
    }

    public UserFull update(String id, JsonNode patch) {
        User u = find(id);
        UserRequest current = new UserRequest(u.title, u.firstName, u.lastName, u.email,
                u.organization, u.dateOfBirth, u.phone, u.picture, u.location);
        apply(u, merger.merge(current, patch, UserRequest.class, "email"));
        return UserFull.of(u); // la transaction enregistre les changements
    }

    /** Cascade : ses évaluations, puis ses modèles (et leurs évaluations), puis lui-même. */
    public IdResponse delete(String id) {
        User u = find(id);
        evaluations.deleteAll(evaluations.findByAuthorId(u.id));
        for (var model : models.findByOwnerId(u.id)) {
            evaluations.deleteAll(evaluations.findByModelId(model.id));
            models.delete(model);
        }
        users.delete(u);
        return new IdResponse(u.id);
    }

    private void apply(User u, UserRequest r) {
        u.title = r.title();
        u.firstName = r.firstName();
        u.lastName = r.lastName();
        u.organization = r.organization();
        u.dateOfBirth = r.dateOfBirth();
        u.phone = r.phone();
        u.picture = r.picture();
        u.location = r.location();
    }
}