<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
    
<%@ page import="com.example.projetweb.Utilisateur" %>
<%@ include file="Base.jsp" %>
<% 
	request.setAttribute("titre", "Accueil");
	boolean erreur = (request.getAttribute("erreur") != null) ? (boolean) request.getAttribute("erreur") : false;
%>

<%
    Utilisateur u = (Utilisateur) session.getAttribute("utilisateur");
%>

<div class="container encart bg-white ">
    <% if (u == null) { %>

    <div class="color-secondary h-75 text-center align-content-center">
        <br>
        <span class="fs-65">Afin d'accéder aux</span>
        <br>
        <span class="fs-55">Fonctionnalités d'EditANE</span>
        <br>
        <br>
        <span class="fs-45">Veuillez vous connecter ou vous inscrire</span>
    </div>
    <div class="d-flex justify-content-around">
        <a class="px-2 py-1" href="Connexion">
            <button class="button2 bg-primary border-0">Se connecter</button>
        </a>
        <a class="px-2 py-1" href="Inscription">
            <button class="button2 bg-primary border-0">S'inscrire</button>
        </a>
    </div>
    <% } else { %>
    <div class="color-secondary h-75 text-center align-content-center">
        <span class="fs-55">Merci de vous être connecté</span>
    </div>
    <div class="d-flex justify-content-around">
        <a class="px-2 py-1" href="ListeDocuments">
            <button class="button3 bg-primary border-0">Liste de Documents</button>
        </a>
        <a class="px-2 py-1" href="AjouterDocument">
            <button class="button3 bg-primary border-0">Accorder des Droits</button>
        </a>
    </div>
    <% } %>

</div>
