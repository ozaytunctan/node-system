package tr.otunctan.node.system.domain.entity;

import tr.otunctan.node.system.domain.valueobject.NodeId;

public abstract class Node {

    protected NodeId id;
    protected String name;
    protected NodeId parentId;

    protected Node(NodeId id, String name, NodeId parentId) {
        this.id = id;
        this.name = name;
        this.parentId = parentId;
    }

    public NodeId getId() {
        return id;
    }

    public void setId(NodeId id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public NodeId getParentId() {
        return parentId;
    }

    public void setParentId(NodeId parentId) {
        this.parentId = parentId;
    }

    public void rename(String newName) {
        validateName(newName);
        this.name = newName;
    }

    private void validateName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name cannot be empty");
    }

    public void move(NodeId newParentId) {
        if (newParentId.equals(this.id))
            throw new IllegalStateException("Folder cannot move into itself");

        this.parentId = newParentId;
    }

    protected boolean deleted;

    public void markDeleted() {
        if (this.deleted)
            throw new IllegalStateException("Already deleted");

        this.deleted = true;
    }

}