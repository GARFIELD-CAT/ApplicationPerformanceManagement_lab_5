package ru.dayagunov.lab_5.configuration;


import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;
import ru.dayagunov.lab_5.websockets.LiveTaskWebSocketHandler;

@Configuration
@EnableWebSocket
public class LiveTaskWebSocketConfig implements WebSocketConfigurer {
    private final LiveTaskWebSocketHandler liveTaskWebSocketHandler;

    public LiveTaskWebSocketConfig(LiveTaskWebSocketHandler liveTaskWebSocketHandler) {
        this.liveTaskWebSocketHandler = liveTaskWebSocketHandler;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(liveTaskWebSocketHandler, "/ws/tasks")
                .setAllowedOrigins("*");
    }
}