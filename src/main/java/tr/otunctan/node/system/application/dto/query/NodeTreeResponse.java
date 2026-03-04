package tr.otunctan.node.system.application.dto.query;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class NodeTreeResponse {

    private UUID id;
    private String name;
    private UUID parentId;
    private List<NodeTreeResponse> children = new ArrayList<>();

    public NodeTreeResponse(UUID id, String name, UUID parentId) {
        this.id = id;
        this.name = name;
        this.parentId = parentId;
    }




}
