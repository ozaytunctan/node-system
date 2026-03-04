package tr.otunctan.node.system.application.ports.out.repository;

import tr.otunctan.node.system.application.dto.query.NodeFlatProjection;
import tr.otunctan.node.system.domain.entity.Node;
import tr.otunctan.node.system.domain.valueobject.NodeId;

import java.util.List;
import java.util.Optional;

public interface NodeQueryRepository {

    Optional<Node> findById(NodeId id);

    List<Node> findByParentId(NodeId parentId);

    boolean existsByParentIdAndName(NodeId parentId, String name);

    List<NodeFlatProjection> findAllActive();
}
