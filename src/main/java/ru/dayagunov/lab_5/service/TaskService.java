package ru.dayagunov.lab_5.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import ru.dayagunov.lab_5.model.Task;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;


@Service
public class TaskService {
    private final List<Task> tasks = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public TaskService(){
        tasks.add(new Task(nextId.getAndIncrement(), "Купить продукты", 0));
        tasks.add(new Task(nextId.getAndIncrement(), "Написать отчет по проекту", 0));
        tasks.add(new Task(nextId.getAndIncrement(), "Запланировать встречу с командой", 0));
    }

    public List<Task> getAllTasks() {
        return tasks;
    }

    public Task createTask(Task newTaskData) {
        // Имитация работы с базой данных
        Task newTask = new Task(nextId.getAndIncrement(), newTaskData.getDescription(), newTaskData.getAmount());

        tasks.add(newTask);

        return newTask;
    }

    public Task getTaskById(Integer taskId) {
        Task task = tasks.stream()
                .filter(t -> t.getId() == taskId)
                .findFirst()
                .orElse(null);

        return task;
    }


    public Task updateTask(Long id, Task newTaskData) {
        // Имитация работы с базой данных
        Task task = tasks.stream()
                .filter(t -> t.getId() == id)
                .findFirst()
                .orElse(null);

        if (task == null) {
            return null;
        }

        task.setCompleted(newTaskData.getCompleted());
        task.setAmount(newTaskData.getAmount());
        task.setDescription(newTaskData.getDescription());
        tasks.set((int)task.getId() - 1, task);

        return task;
    }
}
