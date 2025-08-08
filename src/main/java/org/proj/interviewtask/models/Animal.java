package org.proj.interviewtask.models;

import java.time.LocalDateTime;

public interface Animal {
    Long getId();
    String getName();
    boolean isAlive();
    void setAlive(boolean alive);
    LocalDateTime getCreatedAt();
    LocalDateTime getUpdatedAt();
    boolean canEat();
}
