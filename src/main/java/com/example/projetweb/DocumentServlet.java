package com.example.projetweb;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Servlet implementation class DocumentServlet
 */
@WebServlet("/Document")
public class DocumentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		String idStr = request.getParameter("docId"); // on récupère l'id du document
		Utilisateur u = (Utilisateur) session.getAttribute("utilisateur");
		
		if(u != null) {
			if (idStr != null) {
				// gérer le fait que docId puisse contenir -websocket, à cause de l'url ...
				int index = idStr.indexOf("-");
				idStr = (index != -1) ? idStr.substring(0, index) : idStr;
				int id = Integer.parseInt(idStr); 
				
				session.setAttribute("docId", id);
				session.setAttribute("docText", UtilitaireBD.getTextDocument(id)); // on envoie le texte de la BD
				request.getRequestDispatcher("/WEB-INF/Document.jsp").forward(request, response);
			}
		}
		else {
			response.sendRedirect(request.getContextPath() + "/Accueil");
		}	
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		Utilisateur u = (Utilisateur) session.getAttribute("utilisateur");
		
		String typingText = request.getParameter("typingText");
		int id = session.getAttribute("docId") != null ? (int) session.getAttribute("docId") : 0;
		
		if(u != null) {
			if(id > 0) {
				// on envoie le nouveau texte à la base de données
				UtilitaireBD.modifierDocument(id, typingText); 
				
				request.getSession().setAttribute("docText", typingText);
				WebSocketDocument.notifyAllWatchers();
				request.getRequestDispatcher("/WEB-INF/Document.jsp").forward(request, response);
			}
		}
		else {
			response.sendRedirect(request.getContextPath() + "/Accueil");
		}	
	}

}
