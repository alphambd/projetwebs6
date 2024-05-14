package com.example.projetweb;

import java.io.IOException;
import java.util.ArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/AjouterDocument")
public class AjouterDocument extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	public void init() {
    	UtilitaireBD.init(this.getServletContext());
    }
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		Utilisateur u = (Utilisateur) session.getAttribute("utilisateur");
		
		if(u != null) {
			request.setAttribute("erreur", false);
			request.getRequestDispatcher("WEB-INF/AjouterDocument.jsp").forward(request, response);
		}
		else {
			response.sendRedirect("Accueil");
		}
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		Utilisateur u = (Utilisateur) session.getAttribute("utilisateur");
		
		String groupe, nom, contenu;
		int groupeId;
		String errMessage;
		
		if(u != null) {
			nom = request.getParameter("nom");	
			
			
			
			// Véririfier s'il y a un champ manquant
			if(nom == "") {
				errMessage = "Les informations saisies sont incorrectes !";
				
				request.setAttribute("erreur", true);
				request.setAttribute("errMessage", errMessage);
				session.setAttribute("listeDocs", UtilitaireBD.listeDocuments);
				request.getRequestDispatcher("WEB-INF/AjouterTache.jsp").forward(request, response);
			}
			// Si tous les champs sont rempli
			else {
				groupeId = UtilitaireBD.getUserGroupeId(u.getEmail(), u.getPassword());
				if(groupeId != -1) {
					Document d = UtilitaireBD.ajouterDocument(nom, groupeId); System.out.println(d);
					if(d != null) {
						UtilitaireBD.chargerDocuments();
						session.setAttribute("listeDocs", UtilitaireBD.listeDocuments);
					}				
				}
			}
			
			response.sendRedirect("ListeDocuments");
		}
		else {
			response.sendRedirect("Accueil");
		}
	}
	
}

