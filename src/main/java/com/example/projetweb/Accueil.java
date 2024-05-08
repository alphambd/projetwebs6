package com.example.projetweb;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

// URL : http://localhost:8080/projetWeb/Accueil
@WebServlet("/Accueil")
public class Accueil extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setAttribute("contextPath", request.getContextPath());
		HttpSession session = request.getSession();
		Utilisateur u = (Utilisateur) session.getAttribute("utilisateur");

		System.out.println("OK Bonne URL");
		ParamBD p = new ParamBD();
		try {
			System.out.println("Avant appel BDD");
			p.init(getServletContext());
			System.out.println("Après appel BDD");
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		if (u == null) {
			request.setAttribute("erreur", false);
			request.getRequestDispatcher("WEB-INF/Accueil.jsp").forward(request, response);
		}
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
		String mdp = request.getParameter("password");
		
		// authentification 
		boolean userValid = Utilisateur.authentifier(nom, prenom, pseudo, email, mdp);
		if(!userValid) {
			request.setAttribute("erreur", true);
			request.getRequestDispatcher("WEB-INF/Accueil.jsp").forward(request, response);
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
