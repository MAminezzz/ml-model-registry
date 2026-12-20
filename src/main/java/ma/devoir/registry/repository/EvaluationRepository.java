package ma.devoir.registry.repository;

import java.util.List;
import ma.devoir.registry.domain.Evaluation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EvaluationRepository extends JpaRepository<Evaluation, String> {
    Page<Evaluation> findByModelId(String modelId, Pageable pageable);

    Page<Evaluation> findByAuthorId(String authorId, Pageable pageable);

    List<Evaluation> findByModelId(String modelId);

    List<Evaluation> findByAuthorId(String authorId);
}