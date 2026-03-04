package tr.otunctan.node.system.application.command.node;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tr.otunctan.node.system.application.ports.out.repository.NodeQueryRepository;
import tr.otunctan.node.system.application.ports.out.repository.NodeRepository;
import tr.otunctan.node.system.domain.entity.Folder;
import tr.otunctan.node.system.domain.entity.Node;
import tr.otunctan.node.system.domain.valueobject.NodeId;

@Service
public class MoveNodeCommandHandler {

    private final NodeRepository repository;
    private final NodeQueryRepository nodeQueryRepository;

    public MoveNodeCommandHandler(NodeRepository repository, NodeQueryRepository nodeQueryRepository) {
        this.repository = repository;
        this.nodeQueryRepository = nodeQueryRepository;
    }

    @Transactional
    public void handle(NodeId nodeId, NodeId newParentId) {

        Node node = nodeQueryRepository.findById(nodeId)
                .orElseThrow();

        if (node instanceof Folder folder) {
            folder.move(newParentId);
        } else {
            node.setParentId(newParentId);
        }

        repository.save(node);
    }
}