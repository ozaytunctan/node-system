package tr.otunctan.node.system.infrastructure.persistence.repository.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import tr.otunctan.node.system.application.dto.query.NodeFlatProjection;
import tr.otunctan.node.system.domain.entity.Node;
import tr.otunctan.node.system.infrastructure.persistence.entity.jpa.NodeJpaEntity;

import java.util.List;
import java.util.UUID;

public interface NodeJpaRepository extends JpaRepository<NodeJpaEntity, UUID> {
    boolean existsByParentIdAndName(UUID parentId, String name);

    List<Node> findByParentId(UUID parentId);

    @Modifying
    @Transactional
    @Query(value = """
            WITH RECURSIVE tree AS (
                SELECT id FROM t_nodes WHERE id = :folderId
                UNION ALL
                SELECT n.id
                FROM t_nodes n
                INNER JOIN tree t ON n.parent_id = t.id
            )
            DELETE FROM t_nodes 
            WHERE id IN (SELECT id FROM tree)
            """,
            nativeQuery = true)
    void deleteFolderRecursively(@Param("folderId") UUID folderId);


    @Modifying
    @Transactional
    @Query(value = """
            WITH RECURSIVE tree AS (
                SELECT id
                FROM t_nodes
                WHERE deleted = true AND parent_id IS NULL

                UNION ALL
                
                SELECT n.id
                FROM t_nodes n
                INNER JOIN tree t ON n.parent_id = t.id
                WHERE n.deleted = true
            )
            DELETE FROM t_nodes
            WHERE id IN (SELECT id FROM tree)
            """,
            nativeQuery = true)
    void hardDeleteAllMarkedTrees();

    @Query("""
               SELECT
                    n.id as id,
                    n.name as name,
                    n.parentId as parentId
                FROM NodeJpaEntity n
                WHERE n.deleted = false
            """)
    List<NodeFlatProjection> findAllActiveFlat();
}
