package org.proj.interviewtask.models;

public interface Food {
    Long getId();
    boolean isEdible();
    void setConsumed(boolean consumed);
}
