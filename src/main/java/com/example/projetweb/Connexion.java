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
			response.sendRedirect(request.getContextPath() + "/Accueil");

		}
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// récupération champs formulaire
		String email = request.getParameter("email");
		String mdp = request.getParameter("mdp");
System.out.println(email + "  " + mdp );
				HttpSession session = request.getSession();
		String errMessage;

		// authentification
		int idu = UtilitaireBD.authentifier(email, mdp);
		if(idu == -1) {
			errMessage = "Cet utilisateur n'est pas reconnu, veillez vous inscrire d'abord !";
			request.setAttribute("erreur", true);
			request.setAttribute("errMessage", errMessage);
			request.getRequestDispatcher("Connexion.jsp").forward(request, response);
		} else {
			Utilisateur u = new Utilisateur (email, mdp);
			u.setPrenom(UtilitaireBD.getPrenomByEmail(email));
			session.setAttribute("listeGroupes", UtilitaireBD.listeGroupes);
			session.setAttribute("utilisateur", u);

			response.sendRedirect(request.getContextPath() + "/Accueil");

		}
	}
}
