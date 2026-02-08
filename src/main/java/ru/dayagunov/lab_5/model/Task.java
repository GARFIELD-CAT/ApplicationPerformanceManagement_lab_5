package ru.dayagunov.lab_5.model;

import lombok.*;

@Data
public class Task {
    private final long id;
    private String description;
    private Boolean completed;
    private Integer amount;

    public Task(long id, String description, Integer amount) {
        this.id = id;
        this.description = description;
        this.completed = false;

        if (amount == null) {
            this.amount = 0;
        } else {
            this.amount = amount;
        }
    }
}