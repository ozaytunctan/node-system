package tr.otunctan.node.system.application;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tr.otunctan.node.system.application.command.node.CreateFileCommandHandler;
import tr.otunctan.node.system.application.command.node.CreateFolderCommandHandler;
import tr.otunctan.node.system.application.dto.command.CreateFileCommand;
import tr.otunctan.node.system.application.dto.command.CreateFolderCommand;
import tr.otunctan.node.system.application.dto.query.NodeTreeResponse;
import tr.otunctan.node.system.application.ports.in.service.NodeApplicationService;
import tr.otunctan.node.system.application.query.ListActiveTreeQueryHandler;
import tr.otunctan.node.system.domain.valueobject.NodeId;

import java.util.List;

@RequiredArgsConstructor
@Service
public class NodeApplicationServiceImpl implements NodeApplicationService {

    private final CreateFolderCommandHandler createFolderCommandHandler;
    private final CreateFileCommandHandler createFileCommandHandler;
    private final ListActiveTreeQueryHandler listActiveTreeQueryHandler;

    @Override
    public NodeId createFolder(CreateFolderCommand command) {
        return createFolderCommandHandler.handle(command);
    }

    @Override
    public NodeId createFile(CreateFileCommand command) {
        return createFileCommandHandler.handle(command);
    }

    @Override
    public List<NodeTreeResponse> getListActiveNodeTree() {
        return listActiveTreeQueryHandler.handle();
    }
}
