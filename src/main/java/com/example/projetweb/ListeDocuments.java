package com.example.projetweb;

import java.io.IOException;
import java.util.ArrayList;
import java.sql.Date;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ListeDocuments")
public class ListeDocuments extends HttpServlet {
	
	private static final long serialVersionUID = 1L;
	
	public void init() {
    	UtilitaireBD.init(this.getServletContext());
    	
    	// On charge les documents
    	try {
			UtilitaireBD.chargerDocuments();
		} catch (IOException e) {
			e.printStackTrace();
		}
    }
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		Utilisateur u = (Utilisateur) session.getAttribute("utilisateur");
		if(u != null) {
			session.setAttribute("listeDocs", UtilitaireBD.listeDocuments);
			RequestDispatcher rd = request.getRequestDispatcher("WEB-INF/ListeDocuments.jsp");
			rd.forward(request, response);
		}
		else {
			response.sendRedirect(request.getContextPath() + "/Accueil");
		}
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {	}
	
}
