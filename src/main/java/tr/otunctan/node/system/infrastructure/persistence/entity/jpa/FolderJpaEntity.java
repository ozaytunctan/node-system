package tr.otunctan.node.system.infrastructure.persistence.entity.jpa;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Entity
@DiscriminatorValue("FOLDER")
public class FolderJpaEntity extends NodeJpaEntity {

    public FolderJpaEntity() {
    }
}
