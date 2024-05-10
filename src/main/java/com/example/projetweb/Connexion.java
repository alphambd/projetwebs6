package com.example.projetweb;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/Connexion")
public class Connexion extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("contextPath", request.getContextPath());
        HttpSession session = request.getSession();
        Utilisateur u = (Utilisateur) session.getAttribute("utilisateur");

        if (u == null) {
            request.setAttribute("erreur", false);
            request.getRequestDispatcher("Connexion.jsp").forward(request, response);
        } else {
			request.getRequestDispatcher("Accueil.jsp").forward(request, response);
        }
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// récupération champs formulaire
		String email = request.getParameter("email");
		String mdp = request.getParameter("mdp");

		HttpSession session = request.getSession();
		String errMessage;

		// authentification
		boolean userValid = Utilisateur.authentifier(email, mdp);
		if (!userValid) {
			errMessage = "Cet utilisateur n'est pas reconnu, veillez vous inscrire d'abord !"; // ? mettre le lien d'insc.
			request.setAttribute("erreur", true);
			request.setAttribute("errMessage", errMessage);
			request.getRequestDispatcher("Accueil.jsp").forward(request, response);
		} else {
			session.setAttribute("utilisateur", new Utilisateur(email, mdp));
			request.getRequestDispatcher("Accueil.jsp").forward(request, response);
		}
	}
}
