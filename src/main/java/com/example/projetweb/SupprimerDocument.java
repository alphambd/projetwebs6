package com.example.projetweb;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Servlet implementation class ModifierTache
 */
@WebServlet("/SupprimerDocument")
public class SupprimerDocument extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	public void init() {
    	UtilitaireBD.init(this.getServletContext());
    }
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		String idStr = request.getParameter("docId"); // on récupère l'id du document
		
		if (idStr != null) {
			// gérer le fait que docId puisse contenir -websocket, à cause de l'url ...
			int index = idStr.indexOf("-");
			idStr = (index != -1) ? idStr.substring(0, index) : idStr;
			int id = Integer.parseInt(idStr); 
			
			// supprimer le document
			UtilitaireBD.supprimerDocument(id);
			
			// recharger et renvoyer les documents au client
			UtilitaireBD.chargerDocuments();
			session.setAttribute("listeDocs", UtilitaireBD.listeDocuments);
			response.sendRedirect(request.getContextPath() + "/ListeDocuments");
		}
		else {
			response.sendRedirect(request.getContextPath() + "/ListeDocuments");
		}	
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {	}
}
