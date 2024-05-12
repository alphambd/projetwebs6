package com.example.projetweb;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/Inscription")
public class Inscription extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	public void init() {
    	ParamBD.init(this.getServletContext());
    }
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setAttribute("contextPath", request.getContextPath());
		HttpSession session = request.getSession();
		Utilisateur u = (Utilisateur) session.getAttribute("utilisateur");
		
		// s'il ne s'est pas inscrit, on le rédirige vers l'inscription
		if (u == null) {
			request.setAttribute("erreur", false);
			request.getRequestDispatcher("WEB-INF/Inscription.jsp").forward(request, response);
		}
		// s'il est déjà inscrit ? rediriger vers Accueil
		else {
			response.sendRedirect(request.getContextPath() + "/ListeDocuments");
		}		
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// récupération champs formulaire
		String nom = request.getParameter("nom");
		String prenom = request.getParameter("prenom");
		String email = request.getParameter("email");
		String mdp = request.getParameter("mdp");
		
		String errMessage;
		
		// authentification 
		Utilisateur u = ParamBD.ajouterUtilisateur(nom, prenom, email, mdp);
		if(u == null) {			
			request.setAttribute("erreur", true); 
			request.setAttribute("errMessage", ParamBD.errMessage);
			request.getRequestDispatcher("WEB-INF/Inscription.jsp").forward(request, response);
		}
		else { 
			HttpSession session = request.getSession();
			
			session.setAttribute("erreur", false);
			session.setAttribute("utilisateur", u); 
			response.sendRedirect(request.getContextPath() + "/ListeDocuments");
		}
	}
}
