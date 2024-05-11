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
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setAttribute("contextPath", request.getContextPath());
		HttpSession session = request.getSession();
		Utilisateur u = (Utilisateur) session.getAttribute("utilisateur");
		
		// s'il ne s'est pas inscrit, on le rédirige vers l'inscription
		if (u == null) {
			request.setAttribute("erreur", false);
			request.getRequestDispatcher("Inscription.jsp").forward(request, response);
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
		String pseudo = request.getParameter("pseudo");
		String email = request.getParameter("email");
		String mdp = request.getParameter("mdp");
		
		String errMessage;
		
		// authentification 
		boolean userValid = Utilisateur.isValid(nom, prenom, pseudo, email, mdp);
		if(!userValid) {
			errMessage = "Les informations saisie sont incorrectes !";
			
			request.setAttribute("erreur", true);
			request.setAttribute("errMessage", errMessage);
			request.getRequestDispatcher("Inscription.jsp").forward(request, response);
		}
		else {
			Utilisateur u = new Utilisateur(nom, prenom, pseudo, email, mdp);
			HttpSession session = request.getSession();
			
			session.setAttribute("erreur", false);
			session.setAttribute("utilisateur", u); 
			response.sendRedirect(request.getContextPath() + "/ListeDocuments");
		}
	}
}
