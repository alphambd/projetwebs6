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
    	UtilitaireBD.init(this.getServletContext());
    	
    	// On charge les groupes
    	try {
			UtilitaireBD.chargerGroupes();
		} catch (IOException e) {
			e.printStackTrace();
		}
    }
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setAttribute("contextPath", request.getContextPath());
		HttpSession session = request.getSession();
		Utilisateur u = (Utilisateur) session.getAttribute("utilisateur");
		
		// s'il ne s'est pas inscrit, on le rédirige vers l'inscription
		if (u == null) {
			request.setAttribute("erreur", false);
			session.setAttribute("listeGroupes", UtilitaireBD.listeGroupes);
			request.getRequestDispatcher("WEB-INF/Inscription.jsp").forward(request, response);
		}
		// s'il est déjà inscrit ? rediriger vers Accueil
		else {
			response.sendRedirect(request.getContextPath() + "/ListeDocuments");
		}		
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		
		// récupération champs formulaire
		String nom = request.getParameter("nom");
		String prenom = request.getParameter("prenom");
		String email = request.getParameter("email");
		String mdp = request.getParameter("mdp");
		String groupe = request.getParameter("groupe");
		
		String errMessage;
		
		// authentification 
		int groupeId = UtilitaireBD.ajouterGroupe(groupe);
		Utilisateur u = null;
		
		// Si le groupe n'existe pas, on le créé
		if(groupeId != -1) {
			u = UtilitaireBD.ajouterUtilisateur(nom, prenom, email, mdp, groupeId);
			if(u == null) {			
				request.setAttribute("erreur", true); 
				request.setAttribute("errMessage", UtilitaireBD.errMessage);
				session.setAttribute("listeGroupes", UtilitaireBD.listeGroupes);
				request.getRequestDispatcher("WEB-INF/Inscription.jsp").forward(request, response);
			}
			else {
				UtilitaireBD.chargerGroupes();
			}
		}	
		// Si le groupe existe déjà, on récupère son id
		else if(UtilitaireBD.groupeExists(groupe)) {
			u = UtilitaireBD.ajouterUtilisateur(nom, prenom, email, mdp, UtilitaireBD.getGroupeId(groupe));
		}
		
		// Si l'utilisateur existe, on l'ajoute à la session
		if(u != null) {
			session.setAttribute("erreur", false);
			session.setAttribute("listeGroupes", UtilitaireBD.listeGroupes);
			session.setAttribute("utilisateur", u); 
			response.sendRedirect(request.getContextPath() + "/ListeDocuments");
		}
	}
}
