package tr.otunctan.node.system.infrastructure.scheduling.node;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import tr.otunctan.node.system.application.ports.out.repository.NodeRepository;

@RequiredArgsConstructor
@Component
public class FolderCleanupJob {

    private final NodeRepository repository;

//    @Scheduled(fixedDelay = 5000)
    @Transactional
    public void cleanup() {
        repository.hardDeleteAllMarkedTrees();
    }

}