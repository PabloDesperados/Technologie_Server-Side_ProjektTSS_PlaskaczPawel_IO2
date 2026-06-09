
package com.tss.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.TextMessage;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.List;
/**
 *
 * @author pawel
 */
@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer{
    
    private static final List<WebSocketSession> sessions = new CopyOnWriteArrayList<>();
    
    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry){
        registry.addHandler(new TextWebSocketHandler() {
            @Override
            public void afterConnectionEstablished(WebSocketSession session) throws Exception {
                sessions.add(session);
            }
            
            @Override
            public void afterConnectionClosed(WebSocketSession session, org.springframework.web.socket.CloseStatus status) throws Exception {
                sessions.remove(session);
            }
        }, "/stats-ws").setAllowedOrigins("*");
    }
    
    public static void broadcast(String message){
        for (WebSocketSession session : sessions){
            if (session.isOpen()){
                try {
                    session.sendMessage(new TextMessage(message));
                } catch (Exception e) {
                    sessions.remove(session);
                }
            }
        }
    }
}
