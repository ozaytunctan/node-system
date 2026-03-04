package tr.otunctan.node.system.api.rest;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tr.otunctan.node.system.api.dto.node.CreateFileRequest;
import tr.otunctan.node.system.api.dto.node.request.CreateFolderRequest;
import tr.otunctan.node.system.application.dto.command.CreateFileCommand;
import tr.otunctan.node.system.application.dto.command.CreateFolderCommand;
import tr.otunctan.node.system.application.dto.query.NodeTreeResponse;
import tr.otunctan.node.system.application.ports.in.service.NodeApplicationService;
import tr.otunctan.node.system.domain.valueobject.NodeId;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("/rest/api/v1/node")
public class NodeController {

    private final NodeApplicationService nodeApplicationService;

    @PostMapping(path = "/create-folder")
    public UUID createFolder(@RequestBody @Valid CreateFolderRequest request) {
        CreateFolderCommand folderCommand = CreateFolderCommand.builder()
                .name(request.getName())
                .parentId(new NodeId(request.getParentId()))
                .build();

        NodeId folder = nodeApplicationService.createFolder(folderCommand);
        return folder.getValue();
    }


    @PostMapping(path = "/create-file")
    public UUID createFile(@RequestBody @Valid CreateFileRequest request) {
        CreateFileCommand fileCommand = CreateFileCommand.builder()
                .name(request.getName())
                .parentId(new NodeId(request.getParentId()))
                .data(request.getData())
                .build();

        NodeId file = nodeApplicationService.createFile(fileCommand);
        return file.getValue();
    }


    @GetMapping(path = "/active-list")
    public List<NodeTreeResponse> getListActiveNodeTree() {
        return nodeApplicationService.getListActiveNodeTree();
    }


}
