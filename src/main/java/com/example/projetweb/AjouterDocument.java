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
    	ParamBD.init(this.getServletContext());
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
		String errMessage;
		
		if(u != null) {
			groupe = request.getParameter("groupe");
			nom = request.getParameter("nom");	
			// Véririfier s'il y a un champ manquant
			if(groupe == "" || nom == "") {
				errMessage = "Les informations saisies sont incorrectes !";
				
				request.setAttribute("erreur", true);
				request.setAttribute("errMessage", errMessage);
				request.getRequestDispatcher("WEB-INF/AjouterTache.jsp").forward(request, response);
			}
			// Si tous les champs sont rempli
			else { 
				ArrayList<Document> l = (ArrayList<Document>) session.getAttribute("listeDocs");
				Document d = new Document(nom, groupe);
				l.add(d);
				Document.ajouterDocument(d);
				if(!ParamBD.groupeExists(groupe)) {
					ParamBD.ajouterGroupe(groupe);
					ParamBD.chargerGroupes();
					session.setAttribute("listeGroupes", ParamBD.listeGroupes);
				}
				
				response.sendRedirect("ListeDocuments");
			}
		}
		else {
			response.sendRedirect("Accueil");
		}
	}
	
}

