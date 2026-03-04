package tr.otunctan.node.system.container;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {"tr.otunctan.node.system"})
@EntityScan(basePackages = {"tr.otunctan.node.system.infrastructure.persistence.entity.jpa"})
@EnableJpaRepositories(basePackages = {"tr.otunctan.node.system.infrastructure.persistence.repository.jpa"})
public class NodeSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(NodeSystemApplication.class, args);
    }
}
