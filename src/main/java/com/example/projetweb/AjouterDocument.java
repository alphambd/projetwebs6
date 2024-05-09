package com.example.projetweb;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import jakarta.servlet.RequestDispatcher;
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
			request.getRequestDispatcher("AjouterDocument.jsp").forward(request, response);
		}
		else {
			response.sendRedirect("Accueil");
		}
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		Utilisateur u = (Utilisateur) session.getAttribute("utilisateur");
		
		String idg, nom, contenu;
		
		if(u != null) {
			idg = request.getParameter("groupe_id");
			nom = request.getParameter("nom");	
			contenu = request.getParameter("contenu");
			
			// Véririfier s'il y a un champ manquant
			if(idg == "" || nom == "" || contenu == "") {
				request.setAttribute("erreur", true);
				request.getRequestDispatcher("AjouterTache.jsp").forward(request, response);
			}
			// Si tous les champs sont rempli
			else {
				Document.ajouterDocument(new Document(Integer.parseInt(idg), nom, contenu));
				response.sendRedirect("ListeTaches");
			}
		}
		else {
			response.sendRedirect("Accueil");
		}
	}
	
}

