package tr.otunctan.node.system.domain.entity;

import tr.otunctan.node.system.domain.valueobject.NodeId;

public class Folder extends Node {
    public Folder(NodeId id, String name, NodeId parentId) {
        super(id, name, parentId);
    }


}