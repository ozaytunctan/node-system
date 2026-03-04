package tr.otunctan.node.system.api.dto.node.request;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class CreateFolderRequest {

    private String name;

    private UUID parentId;

}
