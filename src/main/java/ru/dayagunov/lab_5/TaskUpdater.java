package ru.dayagunov.lab_5;

import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.dayagunov.lab_5.model.Task;
import ru.dayagunov.lab_5.service.TaskService;
import ru.dayagunov.lab_5.websockets.LiveTaskWebSocketHandler;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import static org.yaml.snakeyaml.nodes.Tag.STR;

@Component
@Slf4j
public class TaskUpdater {
    private final LiveTaskWebSocketHandler webSocketHandler;
    private final List<Integer> taskIds = Arrays.asList(1, 2, 3);
    private final TaskService taskService;
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

    public TaskUpdater(LiveTaskWebSocketHandler webSocketHandler, TaskService taskService) {
        this.webSocketHandler = webSocketHandler;
        this.taskService = taskService;
        startSimulate();
    }

    private void startSimulate() {
        scheduler.scheduleAtFixedRate(() -> {
            Integer taskId = taskIds.get(new Random().nextInt(taskIds.size()));
            Integer newAmount = new Random().nextInt(10001);
            Task updatedTask = updateTask(taskId, newAmount);

            if (updatedTask != null) {
                webSocketHandler.sendUpdate(updatedTask);
            }
        }, 3, 3, TimeUnit.SECONDS);
    }

    private Task updateTask(Integer taskId, Integer newAmount) {
        Task task = taskService.getTaskById(taskId);

        if (task != null) {
            task.setAmount(newAmount);
            taskService.updateTask(task.getId(), task);

            return task;
        } else {
            log.warn("Task with id={} not found. Skiping update", taskId);
            return null;
        }
    }

    @PreDestroy
    public void stopSimulate() {
        scheduler.shutdown();
        try {
            if (!scheduler.awaitTermination(5, TimeUnit.SECONDS)) {
                scheduler.shutdownNow();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            scheduler.shutdownNow();
        }
    }
}
