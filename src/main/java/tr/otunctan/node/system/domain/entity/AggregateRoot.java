package tr.otunctan.node.system.domain.entity;

import tr.otunctan.node.system.domain.entity.base.BaseEntity;

public abstract class AggregateRoot<ID> extends BaseEntity<ID> {
    public AggregateRoot(ID id) {
        super(id);
    }

}
