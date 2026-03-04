package tr.otunctan.node.system.application.command.node;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tr.otunctan.node.system.application.dto.command.CreateFileCommand;
import tr.otunctan.node.system.application.ports.out.repository.NodeQueryRepository;
import tr.otunctan.node.system.application.ports.out.repository.NodeRepository;
import tr.otunctan.node.system.domain.entity.FileNode;
import tr.otunctan.node.system.domain.entity.Folder;
import tr.otunctan.node.system.domain.entity.Node;
import tr.otunctan.node.system.domain.valueobject.NodeId;

import java.util.UUID;

@Service
public class CreateFileCommandHandler {

    private final NodeRepository nodeRepository;
    private final NodeQueryRepository nodeQueryRepository;

    public CreateFileCommandHandler(NodeRepository nodeRepository, NodeQueryRepository nodeQueryRepository) {
        this.nodeRepository = nodeRepository;
        this.nodeQueryRepository = nodeQueryRepository;
    }

    @Transactional
    public NodeId handle(CreateFileCommand command) {


        Node parent = nodeQueryRepository.findById(command.getParentId())
                .orElseThrow(() -> new IllegalArgumentException("Parent not found"));

        if (!(parent instanceof Folder)) {
            throw new IllegalStateException("File must be inside a folder");
        }

        // Aynı isim kontrolü
        boolean exists = nodeQueryRepository.existsByParentIdAndName(
                command.getParentId(),
                command.getName()
        );

        if (exists) {
            throw new IllegalStateException("File with same name already exists");
        }

        // File oluştur
        FileNode file = new FileNode(
                new NodeId(UUID.randomUUID()),
                command.getName(),
                command.getParentId(),
                command.getData()
        );

        nodeRepository.save(file);

        return file.getId();
    }
}