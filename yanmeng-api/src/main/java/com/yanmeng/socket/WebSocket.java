package com.yanmeng.socket;


import jakarta.websocket.OnClose;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/**
 * DATETIME: 2024/1/29 14:19
 * USER: admin
 **/
@Component
@ServerEndpoint("/chat/websocket/{userId}")
@Slf4j
public class WebSocket {
    private Session session;

    private static final CopyOnWriteArraySet<WebSocket> webSockets = new CopyOnWriteArraySet<>();
    private static final ConcurrentHashMap<String, Session> sessions = new ConcurrentHashMap<>();

    @OnOpen
    public void onOpen(@PathParam("userId") String userId, Session session){
        this.session = session;
        webSockets.add(this);
        sessions.put(userId, session);
        log.info("【websocket消息】有新的连接，总数:{}", webSockets.size());
        log.info("【websocket消息】有新的用户连接,{}", sessions.get(userId));
    }

    @OnClose
    public void onClose(@PathParam("userId") String userId){
        webSockets.remove(this);
        sessions.remove(userId);
//        log.info("【websocket消息】连接断开，总数：{}", webSockets.size());
    }

    @OnMessage
    public void onMessage(String message){
        log.info("【WebSocket消息】收到客户端发来的消息：{}", message);
    }

    public static void sendMessage(String userId, String message){
        if(sessions.isEmpty()) return;
        Session session = sessions.get(userId);
        if(sessions.isEmpty()) return;
        try {
            session.getBasicRemote().sendText(message);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void toAllSendMessage(String message) {
        for (WebSocket webSocket: webSockets) {
            log.info("【websocket消息】广播消息, message={}", message);
            try {
                webSocket.session.getBasicRemote().sendText(message);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

}
