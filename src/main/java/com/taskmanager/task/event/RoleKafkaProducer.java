package com.taskmanager.task.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Slf4j
@Component
@RequiredArgsConstructor
public class RoleKafkaProducer {

    private final KafkaTemplate<String, RoleCreatedEvent> kafkaTemplate;

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void publishAfterCommit(RoleCreatedEvent event){
        log.info("Publishing role-created event: {}", event);

        kafkaTemplate.send(
                "role-created",
                Integer.toString(event.roleId()),
                event
        ).whenComplete((result, error) -> {

            if (error != null) {
                log.error(
                        "Failed to publish role-created event for role {}",
                        event.roleId(),
                        error
                );
            } else {
                log.info(
                        "Successfully published role-created event. Topic: {}, Offset: {}",
                        result.getRecordMetadata().topic(),
                        result.getRecordMetadata().offset()
                );
            }
        });
    }

}
