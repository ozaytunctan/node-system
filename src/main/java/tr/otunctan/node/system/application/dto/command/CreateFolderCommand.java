package tr.otunctan.node.system.application.dto.command;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tr.otunctan.node.system.domain.valueobject.NodeId;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateFolderCommand {

    private String name;

    private NodeId parentId;


}
