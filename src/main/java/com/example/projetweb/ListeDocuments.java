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
	public ArrayList<Document> listeDocs = new ArrayList<>();
	
	public ListeDocuments() {
		super();
		for(int i = 0; i<5; i++) {
			listeDocs.add(new Document(i, "Document"+i, "Contenu document"+i));
		}
	}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		Utilisateur u = (Utilisateur) session.getAttribute("utilisateur");
		if(u != null) {
			session.setAttribute("listeDocs", listeDocs);
			RequestDispatcher rd = request.getRequestDispatcher("ListeDocuments.jsp");
			rd.forward(request, response);
		}
		else {
			response.sendRedirect(request.getContextPath() + "/Accueil");
		}
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}
	
}
