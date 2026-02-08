package ru.dayagunov.lab_5.model;

import lombok.*;

@Data
public class Task {
    private final long id;
    private String description;
    private Boolean completed;
    private Integer amount;

    public Task(long id, String description) {
        this.id = id;
        this.description = description;
        this.completed = false;
        this.amount = 0;
    }
}