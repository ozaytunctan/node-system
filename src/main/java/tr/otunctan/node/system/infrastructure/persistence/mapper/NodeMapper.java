package tr.otunctan.node.system.infrastructure.persistence.mapper;

import org.springframework.stereotype.Component;
import tr.otunctan.node.system.domain.entity.FileNode;
import tr.otunctan.node.system.domain.entity.Folder;
import tr.otunctan.node.system.domain.entity.Node;
import tr.otunctan.node.system.domain.valueobject.NodeId;
import tr.otunctan.node.system.infrastructure.persistence.entity.jpa.FileJpaEntity;
import tr.otunctan.node.system.infrastructure.persistence.entity.jpa.FolderJpaEntity;
import tr.otunctan.node.system.infrastructure.persistence.entity.jpa.NodeJpaEntity;

import java.util.UUID;

@Component
public class NodeMapper {

    // =========================
    // JPA → DOMAIN
    // =========================

    public Node toDomain(NodeJpaEntity entity) {

        if (entity == null) return null;

        if (entity instanceof FolderJpaEntity folderEntity) {

            return new Folder(
                    new NodeId(folderEntity.getId()),
                    folderEntity.getName(),
                    mapParent(folderEntity.getParentId())
            );
        }

        if (entity instanceof FileJpaEntity fileEntity) {

            return new FileNode(
                    new NodeId(fileEntity.getId()),
                    fileEntity.getName(),
                    mapParent(fileEntity.getParentId()),
                    fileEntity.getData()
            );
        }

        throw new IllegalArgumentException("Unknown node type: " + entity.getClass());
    }


    // =========================
    // DOMAIN → JPA
    // =========================

    public NodeJpaEntity toEntity(Node domain) {

        if (domain == null) return null;

        if (domain instanceof Folder folder) {

            FolderJpaEntity entity = new FolderJpaEntity();
            entity.setId(folder.getId().getValue());
            entity.setName(folder.getName());
            entity.setParentId(mapParentId(folder.getParentId()));

            return entity;
        }

        if (domain instanceof FileNode file) {

            FileJpaEntity entity = new FileJpaEntity();
            entity.setId(file.getId().getValue());
            entity.setName(file.getName());
            entity.setParentId(mapParentId(file.getParentId()));
            entity.setData(file.getData());
            entity.setSize(file.getSize());

            return entity;
        }

        throw new IllegalArgumentException("Unknown node type: " + domain.getClass());
    }


    // =========================
    // Helper Methods
    // =========================

    private NodeId mapParent(UUID parentId) {
        return parentId == null ? null : new NodeId(parentId);
    }

    private UUID mapParentId(NodeId parentId) {
        return parentId == null ? null : parentId.getValue();
    }
}