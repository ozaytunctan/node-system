package tr.otunctan.node.system.application.ports.in.service;

import tr.otunctan.node.system.application.dto.command.CreateFileCommand;
import tr.otunctan.node.system.application.dto.command.CreateFolderCommand;
import tr.otunctan.node.system.application.dto.query.NodeTreeResponse;
import tr.otunctan.node.system.domain.valueobject.NodeId;

import java.util.List;

public interface NodeApplicationService {

    NodeId createFolder(CreateFolderCommand command);

    NodeId createFile(CreateFileCommand command);

    List<NodeTreeResponse> getListActiveNodeTree();


}
