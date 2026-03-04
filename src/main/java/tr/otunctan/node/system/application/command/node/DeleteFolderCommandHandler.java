package tr.otunctan.node.system.application.command.node;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tr.otunctan.node.system.application.ports.out.repository.NodeQueryRepository;
import tr.otunctan.node.system.application.ports.out.repository.NodeRepository;
import tr.otunctan.node.system.domain.entity.Folder;
import tr.otunctan.node.system.domain.entity.Node;
import tr.otunctan.node.system.domain.valueobject.NodeId;

@RequiredArgsConstructor
@Service
public class DeleteFolderCommandHandler {

    private final NodeRepository repository;
    private final NodeQueryRepository queryRepository;

    public void execute(NodeId folderId) {

        Node node = queryRepository.findById(folderId)
                .orElseThrow(() -> new IllegalArgumentException("Not found"));

        if (!(node instanceof Folder)) {
            throw new IllegalStateException("Only folder can be deleted recursively");
        }

        node.markDeleted();

        repository.save(node);

        // Domain Event
        // publish FolderDeletedEvent
    }
}