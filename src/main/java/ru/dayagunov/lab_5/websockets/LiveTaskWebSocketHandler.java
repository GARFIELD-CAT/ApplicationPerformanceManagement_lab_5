package ru.dayagunov.lab_5.websockets;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import ru.dayagunov.lab_5.model.Task;
import ru.dayagunov.lab_5.service.TaskService;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Component
@Slf4j
@RequiredArgsConstructor
public class LiveTaskWebSocketHandler extends TextWebSocketHandler {
    private final TaskService taskService;
    private final ObjectMapper objectMapper;

    private Set<WebSocketSession> sessions = ConcurrentHashMap.newKeySet();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        sessions.add(session);
        sendFullTaskInfo(session);
    }

    private void sendFullTaskInfo(WebSocketSession session) {
        log.info("request to websocket");
        try {
            var fullList = taskService.getAllTasks();
            if (sessions.isEmpty()) return;
            String json = objectMapper.writeValueAsString(fullList);
            session.sendMessage(new TextMessage(json));
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void sendUpdate(Task update) {
        try {
            if (sessions.isEmpty()) return;
            String json = objectMapper.writeValueAsString(update);

            sessions.forEach(session->{
                if(session.isOpen()){
                    try {
                        session.sendMessage(new TextMessage(json));
                    } catch (IOException e) {
                        log.error(e.getMessage());
                        throw new RuntimeException(e);
                    }
                }
            });
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        super.afterConnectionClosed(session, status);
    }
}