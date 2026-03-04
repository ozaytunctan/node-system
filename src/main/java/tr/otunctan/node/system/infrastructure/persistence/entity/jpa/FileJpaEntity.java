package tr.otunctan.node.system.infrastructure.persistence.entity.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@DiscriminatorValue("FILE")
public class FileJpaEntity extends NodeJpaEntity {


    @JdbcTypeCode(SqlTypes.BINARY)
    @Lob
    @Column(name="data", columnDefinition="bytea")
    private byte[] data;

    private long size;

}