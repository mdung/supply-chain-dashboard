package com.supplychain.websocket;

import com.supplychain.model.Notification;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
public class NotificationWebSocketHandler {
    private final SimpMessagingTemplate messagingTemplate;
    
    public NotificationWebSocketHandler(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }
    
    public void sendNotification(Long userId, Notification notification) {
        messagingTemplate.convertAndSend("/topic/notifications/" + userId, notification);
    }
    
    public void sendGlobalNotification(Notification notification) {
        messagingTemplate.convertAndSend("/topic/notifications", notification);
    }
}

