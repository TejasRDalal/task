package com.taskmanager.task.event;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class RoleKafkaConsumer {

    @KafkaListener(topics = "role-created")
    public void onRoleCreated(RoleCreatedEvent event){
        log.info("Received role-created for ID {} and name {}",
                event.roleId(), event.roleName());
    }
}

