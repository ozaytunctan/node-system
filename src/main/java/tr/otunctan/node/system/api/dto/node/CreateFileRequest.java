package tr.otunctan.node.system.api.dto.node;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;


@Getter
@Setter
@NoArgsConstructor
public class CreateFileRequest {

    @NotNull
    private UUID parentId;

    @NotNull
    private String name;

    @NotNull
    private byte[] data;

}
