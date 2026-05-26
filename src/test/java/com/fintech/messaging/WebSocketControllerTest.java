package com.fintech.messaging;

import com.fintech.messaging.controller.WebSocketController;
import com.fintech.messaging.model.Message;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.messaging.simp.stomp.StompHeaders;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.messaging.simp.stomp.StompSessionHandlerAdapter;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;
import org.springframework.web.socket.messaging.WebSocketStompClient;
import org.springframework.web.socket.sockjs.client.SockJsClient;
import org.springframework.web.socket.sockjs.client.WebSocketTransport;
import org.springframework.web.socket.sockjs.frame.Jackson2SockJsMessageCodec;

import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

@SpringBootTest
public class WebSocketControllerTest {

    @Autowired
    private SimpMessageSendingOperations messagingTemplate;

    @Autowired
    private WebSocketController webSocketController;

    @Test
    public void testWebSocket() throws ExecutionException, InterruptedException, TimeoutException {
        WebSocketStompClient stompClient = new WebSocketStompClient(new StandardWebSocketClient());
        stompClient.setMessageCodec(new Jackson2SockJsMessageCodec());
        SockJsClient sockJsClient = new SockJsClient(new WebSocketTransport(new StandardWebSocketClient()));
        stompClient.setSockJsClient(sockJsClient);
        StompSession session = stompClient.connect("ws://localhost:8080/ws", new StompSessionHandlerAdapter() {}).get(1, java.util.concurrent.TimeUnit.SECONDS);

        CompletableFuture<Message> future = new CompletableFuture<>();
        session.subscribe("/topic/messages", (message) -> {
            future.complete(new Message(message.getPayload()));
        });

        messagingTemplate.convertAndSend("/app/chat", new Message("Hello, WebSocket!"));

        Message receivedMessage = future.get(1, java.util.concurrent.TimeUnit.SECONDS);
        assert receivedMessage.getContent().equals("Hello, WebSocket!");
    }
}