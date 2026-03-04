package tr.otunctan.node.system.application.command.node;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tr.otunctan.node.system.application.dto.command.CreateFolderCommand;
import tr.otunctan.node.system.application.ports.out.repository.NodeRepository;
import tr.otunctan.node.system.domain.entity.Folder;
import tr.otunctan.node.system.domain.valueobject.NodeId;

import java.util.UUID;

@Service
public class CreateFolderCommandHandler {

    private final NodeRepository repository;

    public CreateFolderCommandHandler(NodeRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public NodeId handle(CreateFolderCommand command) {
        Folder folder = new Folder(
                new NodeId(UUID.randomUUID()),
                command.getName(),
                command.getParentId()
        );
        repository.save(folder);
        return folder.getId();
    }
}