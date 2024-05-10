<%@ page import="com.example.projetweb.Utilisateur" %>
<link rel="stylesheet" type="text/css" href="style/header.css">

<%
    Utilisateur u = (Utilisateur) session.getAttribute("utilisateur");
%>
<nav class="navbar navbar-expand-lg bg-white height-header ">
    <div>
        <a class="navbar-brand" href="">
            <img src="images/logo.png" alt="Logo">
        </a>
    </div>
    <div class="d-flex justify-content-between w-100 ">
        <div class="d-flex align-self-center">
            <% if (u != null) { %>
            <a class="navbar-link px-2 color-secondary" href="ListeDocuments">Liste de Documents</a>
            <a class="navbar-link px-2 color-secondary" href="AjouterDocument">Accorder des droits</a>
            <% } %>
        </div>
        <div class="d-flex align-self-center">
            <% if (u == null) { %>
            <a class="px-2 py-1" href="Accueil">
                <button class="button bg-primary border-0">Se connecter</button>
            </a>
            <a class="px-2 py-1" href="Inscription">
                <button class="button bg-primary border-0">S'inscrire</button>
            </a>
            <% } else { %>
            <span><%= u.getPseudo() %> </span>
            <a class="button is-primary" href="Deconnexion">Se déconnecter</a>
            <% } %>
        </div>
    </div>
</nav>