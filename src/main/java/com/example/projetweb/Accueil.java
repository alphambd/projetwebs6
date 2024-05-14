package com.example.projetweb;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/Accueil")
public class Accueil extends HttpServlet {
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
		session.setAttribute("listeGroupes", UtilitaireBD.listeGroupes);
		Utilisateur u = (Utilisateur) session.getAttribute("utilisateur");
		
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
		String email = request.getParameter("email");
		String mdp = request.getParameter("mdp");
		
		HttpSession session = request.getSession();
		String errMessage;
		
		// authentification 
		int idu = UtilitaireBD.authentifier(email, mdp); 
		if(idu == -1) { 
			errMessage = "Cet utilisateur n'est pas reconnu, veillez vous inscrire d'abord !"; // ? mettre le lien d'insc.
			request.setAttribute("erreur", true);
			request.setAttribute("errMessage", errMessage);
			request.getRequestDispatcher("WEB-INF/Accueil.jsp").forward(request, response);
		}
		else { 
			Utilisateur u = new Utilisateur (email, mdp);
			u.setPrenom(UtilitaireBD.getPrenomByEmail(email));
			
			session.setAttribute("listeGroupes", UtilitaireBD.listeGroupes);
			session.setAttribute("utilisateur", u);
			response.sendRedirect(request.getContextPath() + "/ListeDocuments");
		}
	}
}
