package tr.otunctan.node.system.application.ports.out.repository;

import tr.otunctan.node.system.domain.entity.Node;
import tr.otunctan.node.system.domain.valueobject.NodeId;

public interface NodeRepository {

    void save(Node node);

    void delete(NodeId id);

    void deleteFolderRecursively(NodeId folderId);

    void hardDeleteAllMarkedTrees();
}
