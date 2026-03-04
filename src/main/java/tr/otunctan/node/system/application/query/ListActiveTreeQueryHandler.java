package tr.otunctan.node.system.application.query;

import org.springframework.stereotype.Service;
import tr.otunctan.node.system.application.dto.query.NodeFlatProjection;
import tr.otunctan.node.system.application.dto.query.NodeTreeResponse;
import tr.otunctan.node.system.application.ports.out.repository.NodeQueryRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * @author ozay.tunctan
 */

@Service
public class ListActiveTreeQueryHandler {

    private final NodeQueryRepository nodeQueryRepository;

    public ListActiveTreeQueryHandler(NodeQueryRepository nodeQueryRepository) {
        this.nodeQueryRepository = nodeQueryRepository;
    }

    public List<NodeTreeResponse> handle() {
        List<NodeFlatProjection> flatNodes = nodeQueryRepository.findAllActive();
        return buildTree(flatNodes);
    }

    private List<NodeTreeResponse> buildTree(List<NodeFlatProjection> nodes) {
        Map<UUID, NodeTreeResponse> map = new HashMap<>();

        for (NodeFlatProjection node : nodes) {
            map.put(
                    node.getId(),
                    new NodeTreeResponse(node.getId(), node.getName(), node.getParentId())
            );
        }

        List<NodeTreeResponse> roots = new ArrayList<>();

        //parent child bağlantısı
        for (NodeTreeResponse node : map.values()) {
            if (node.getParentId() == null) {
                roots.add(node);
            } else {
                NodeTreeResponse parent = map.get(node.getParentId());
                if (parent != null) {
                    parent.getChildren().add(node);
                }
            }
        }
        return roots;
    }
}
