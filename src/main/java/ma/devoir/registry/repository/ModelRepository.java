package ma.devoir.registry.repository;

import java.util.List;
import ma.devoir.registry.domain.MlModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ModelRepository extends JpaRepository<MlModel, String> {
    Page<MlModel> findByOwnerId(String ownerId, Pageable pageable);

    List<MlModel> findByOwnerId(String ownerId);

    @Query("select m from MlModel m where :tag member of m.tags")
    Page<MlModel> findByTag(@Param("tag") String tag, Pageable pageable);

    @Query(value = "select distinct t from MlModel m join m.tags t order by t",
            countQuery = "select count(distinct t) from MlModel m join m.tags t")
    Page<String> findAllTags(Pageable pageable);
}