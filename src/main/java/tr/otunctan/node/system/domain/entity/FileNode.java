package tr.otunctan.node.system.domain.entity;

import tr.otunctan.node.system.domain.valueobject.NodeId;

public class FileNode extends Node {

    private byte[] data;
    private long size;

    public FileNode(NodeId id, String name, NodeId parentId, byte[] data) {
        super(id, name, parentId);
        this.data = data;
        this.size = data.length;
    }

    public void replaceContent(byte[] newData) {
        this.data = newData;
        this.size = newData.length;
    }

    public byte[] getData() {
        return data;
    }

    public long getSize() {
        return size;
    }
}