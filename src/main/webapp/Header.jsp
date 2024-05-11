<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ page import="com.example.projetweb.Utilisateur" %>

<link rel="stylesheet" type="text/css" href="style/header.css">

<%
    Utilisateur u = (Utilisateur) session.getAttribute("utilisateur");
%>
<nav class="navbar navbar-expand-lg bg-white height-header ">
    <div>
        <a class="navbar-brand" href="Accueil">
            <img src="images/logo.png" alt="Logo">
        </a>
    </div>
    <div class="d-flex justify-content-between w-100 ">
        <div class="d-flex align-self-center">
            <% if (u != null) { %>
            <h2 id="listeDocuments" class="active">
                <a class="navbar-link px-4 color-secondary active" href="ListeDocuments">Liste de Documents</a>
            </h2>
            <h2 id="AccorderDroits">
                <a class="navbar-link px-4 color-secondary" href="AjouterDocument">Accorder des Droits</a>
            </h2>
            <% } %>
        </div>
        <div class="d-flex align-self-center">
            <% if (u == null) { %>
            <a class="px-2 py-1" href="Connexion">
                <button class="button bg-primary border-0">Se connecter</button>
            </a>
            <a class="px-2 py-1" href="Inscription">
                <button class="button bg-primary border-0">S'inscrire</button>
            </a>
            <% } else { %>
            <div class="align-self-center pr-4">
                <img class="icon" src="images/utilisateur.png" alt="Icone utilisateur">
                <span><%= u.getPseudo() %></span>
            </div>
            <a class="px-2 py-1" href="Deconnexion">
                <button class="button bg-primary border-0">Se déconnecter</button>
            </a>
            <% } %>
        </div>
    </div>
</nav>