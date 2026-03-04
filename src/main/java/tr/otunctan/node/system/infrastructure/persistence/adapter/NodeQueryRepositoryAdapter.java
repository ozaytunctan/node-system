package tr.otunctan.node.system.infrastructure.persistence.adapter;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tr.otunctan.node.system.application.dto.query.NodeFlatProjection;
import tr.otunctan.node.system.application.ports.out.repository.NodeQueryRepository;
import tr.otunctan.node.system.domain.entity.Node;
import tr.otunctan.node.system.domain.valueobject.NodeId;
import tr.otunctan.node.system.infrastructure.persistence.mapper.NodeMapper;
import tr.otunctan.node.system.infrastructure.persistence.repository.jpa.NodeJpaRepository;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Component
public class NodeQueryRepositoryAdapter implements NodeQueryRepository {

    private final NodeJpaRepository nodeJpaRepository;
    private final NodeMapper mapper;

    @Override
    public Optional<Node> findById(NodeId id) {
        return nodeJpaRepository.findById(id.getValue())
                .map(mapper::toDomain);
    }

    @Override
    public List<Node> findByParentId(NodeId parentId) {
        return nodeJpaRepository.findByParentId(parentId.getValue());
    }


    @Override
    public boolean existsByParentIdAndName(NodeId parentId, String name) {
        return nodeJpaRepository.existsByParentIdAndName(parentId.getValue(), name);
    }

    @Override
    public List<NodeFlatProjection> findAllActive() {
        return nodeJpaRepository.findAllActiveFlat();
    }
}
