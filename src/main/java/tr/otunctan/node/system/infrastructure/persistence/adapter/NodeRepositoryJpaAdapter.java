package tr.otunctan.node.system.infrastructure.persistence.adapter;

import org.springframework.stereotype.Component;
import tr.otunctan.node.system.application.ports.out.repository.NodeRepository;
import tr.otunctan.node.system.domain.entity.Node;
import tr.otunctan.node.system.domain.valueobject.NodeId;
import tr.otunctan.node.system.infrastructure.persistence.mapper.NodeMapper;
import tr.otunctan.node.system.infrastructure.persistence.repository.jpa.NodeJpaRepository;

import java.util.List;
import java.util.Optional;

@Component
public class NodeRepositoryJpaAdapter implements NodeRepository {

    private final NodeJpaRepository nodeJpaRepository;
    private final NodeMapper mapper;

    public NodeRepositoryJpaAdapter(NodeJpaRepository nodeJpaRepository, NodeMapper mapper) {
        this.nodeJpaRepository = nodeJpaRepository;
        this.mapper = mapper;
    }

    @Override
    public void save(Node node) {
        nodeJpaRepository.save(mapper.toEntity(node));
    }

    @Override
    public void delete(NodeId id) {
        nodeJpaRepository.deleteById(id.getValue());
    }


    @Override
    public void deleteFolderRecursively(NodeId folderId) {
        nodeJpaRepository.deleteFolderRecursively(folderId.getValue());
    }

    @Override
    public void hardDeleteAllMarkedTrees() {
        nodeJpaRepository.hardDeleteAllMarkedTrees();
    }
}
