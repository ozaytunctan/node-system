CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE TABLE  t_nodes(
    id uuid NOT NULL DEFAULT uuid_generate_v4(),
    node_type varchar(60) NOT NULL ,
    name varchar(150) ,
    data bytea,
    size int8 ,
    deleted boolean not null default false,
    parent_id uuid,
    PRIMARY KEY(id),
    FOREIGN KEY (parent_id) REFERENCES t_nodes(id) ON DELETE CASCADE
);