package tr.otunctan.node.system.domain.valueobject;

import java.util.UUID;

public class NodeId extends BaseId<UUID> {
    public NodeId(UUID value) {
        super(value);
    }
}
