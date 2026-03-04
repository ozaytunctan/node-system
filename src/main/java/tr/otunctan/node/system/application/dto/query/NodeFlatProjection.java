package tr.otunctan.node.system.application.dto.query;

import java.util.UUID;

public interface NodeFlatProjection {
    UUID getId();

    String getName();

    UUID getParentId();
}
