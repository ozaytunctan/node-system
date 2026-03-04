ALTER TABLE t_nodes
    ADD CONSTRAINT uq_parent_name UNIQUE (parent_id, name);