<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.example.projetweb.Utilisateur" %>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %> 
<%
	Utilisateur u = (Utilisateur) session.getAttribute("utilisateur");
%>
<!DOCTYPE html>
<html>
  <head>
    <meta charset="UTF-8">
    <title><%= request.getAttribute("titre") %></title>
    <link rel="stylesheet" href="style.css">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bulma@0.9.4/css/bulma.min.css">
  </head>
  <body>
    <nav class="navbar" role="navigation" aria-label="main navigation">
	  <div class="navbar-brand">
	    <h1 class="title is-4">
	      <a class="navbar-item" href="">Document editor</a>
		</h1>
	  </div>
	  <div class="navbar-menu">
	    <div class="navbar-start">
		  <a class="navbar-item" href="ListeDocuments">liste</a>
		  <a class="navbar-item" href="AjouterDocument">ajouter</a>
		</div>
		<div class="navbar-end">
<%		
		if(u != null) {
%>			
		  <div class="navbar-item has-background-primary-light has-text-primary">
		    <p><%= u.getPrenom() %></p>
		  </div>
<%		  
		}
%>
		  <div class="navbar-item">
		    <div class="buttons">
<%
			if(u == null) {
%>				
			  <a class="button is-primary" href="Accueil">Se connecter</a><br>
		  	  <a class="button is-primary" href="Inscription">S'inscrire</a>
<%
			}
			else {
%>			  
			  <a class="button is-primary" href="Deconnexion">Se déconnecter</a>
<%
			}
%>			 			
			</div>
		  </div>
		</div>
	  </div>
	</nav>