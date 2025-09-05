package com.example.scheduler;

import com.example.model.PersonEntity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Slf4j
public class SimpleScheduler {

    private long counter = 1;

    @Scheduled(fixedRate = 5000)
    public void schedule() {
        PersonEntity personEntity = PersonEntity.builder()
                .id(counter)
                .name("name" + counter)
                .email("email" + counter + "@gmail.com")
                .createdAt(LocalDateTime.now())
                .build();
        counter++;
        log.info("Person created: {}", personEntity);
    }
}
