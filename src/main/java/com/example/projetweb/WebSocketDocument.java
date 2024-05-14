package com.example.projetweb;

import java.io.IOException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

import jakarta.servlet.http.HttpServlet;
import jakarta.websocket.OnClose;
import jakarta.websocket.OnError;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.ServerEndpoint;


@ServerEndpoint("/Document-websocket")
public class WebSocketDocument extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	public static final Set<Session> connexions = new CopyOnWriteArraySet<>();

	@OnOpen
	public void onOpen(Session session) {
		connexions.add(session);
	}
	
	@OnClose
	public void onClose(Session session) {
		connexions.remove(session);
	}
	
	@OnError
	public void onError(Throwable t) {
		System.out.println("Websocket error : "+t.getMessage());
	}
	
	@OnMessage
	public void message(Session session, String message) {
		try {
			session.getBasicRemote().sendText(message);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static void notifyAllWatchers() {
		for(Session session : connexions) {
			try {
				session.getBasicRemote().sendText("Changement détecté"); System.out.println("Changement détécté !");
			} catch(Exception e) {
				connexions.remove(session);
			}
		}
	}
}
