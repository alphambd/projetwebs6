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
    <title>Document<%--= request.getAttribute("titre") --%></title>
    <link rel="stylesheet" href="css/document.css">
  </head>
  <body>
    <%-- 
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
		    <p><%= u.getPseudo() %></p>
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
			  <a class="button is-primary" href="ListeDocuments">Enregistrer</a>
<%
			}
%>			 			
			</div>
		  </div>
		</div>
	  </div>
	</nav>
  --%>	
	
    <div class="container">
      <div class="options">
        <!-- Text Format --> 
        <button id="bold" class="option-button format">
          <i class="fa-solid fa-bold"></i>
        </button>
        <button id="italic" class="option-button format">
          <i class="fa-solid fa-italic"></i>
        </button>
        <button id="underline" class="option-button format">
          <i class="fa-solid fa-underline"></i>
        </button>
        <button id="strikethrough" class="option-button format">
          <i class="fa-solid fa-strikethrough"></i>
        </button>
        <button id="superscript" class="option-button script">
          <i class="fa-solid fa-superscript"></i>
        </button>
        <button id="subscript" class="option-button script">
          <i class="fa-solid fa-subscript"></i>
        </button>

        <!-- List -->
        <button id="insertOrderedList" class="option-button">
          <div class="fa-solid fa-list-ol"></div>
        </button>
        <button id="insertUnorderedList" class="option-button">
          <i class="fa-solid fa-list"></i>
        </button>

        <!-- Undo/Redo -->
        <button id="undo" class="option-button">
          <i class="fa-solid fa-rotate-left"></i>
        </button>
        <button id="redo" class="option-button">
          <i class="fa-solid fa-rotate-right"></i>
        </button>

        <!-- Link -->
        <button id="createLink" class="adv-option-button">
          <i class="fa fa-link"></i>
        </button>
        <button id="unlink" class="option-button">
          <i class="fa fa-unlink"></i>
        </button>

        <!-- Alignment -->
        <button id="justifyLeft" class="option-button align">
          <i class="fa-solid fa-align-left"></i>
        </button>
        <button id="justifyCenter" class="option-button align">
          <i class="fa-solid fa-align-center"></i>
        </button>
        <button id="justifyRight" class="option-button align">
          <i class="fa-solid fa-align-right"></i>
        </button>
        <button id="justifyFull" class="option-button align">
          <i class="fa-solid fa-align-justify"></i>
        </button>
        <button id="indent" class="option-button spacing">
          <i class="fa-solid fa-indent"></i>
        </button>
        <button id="outdent" class="option-button spacing">
          <i class="fa-solid fa-outdent"></i>
        </button>

        <!-- Headings -->
        <select id="formatBlock" class="adv-option-button">
          <option value="H1">H1</option>
          <option value="H2">H2</option>
          <option value="H3">H3</option>
          <option value="H4">H4</option>
          <option value="H5">H5</option>
          <option value="H6">H6</option>
        </select>

        <!-- Font -->
        <select id="fontName" class="adv-option-button"></select>
        <select id="fontSize" class="adv-option-button"></select>

        <!-- Color -->
        <div class="input-wrapper">
          <input type="color" id="foreColor" class="adv-option-button" />
          <label for="foreColor">Font Color</label>
        </div>
        <div class="input-wrapper">
          <input type="color" id="backColor" class="adv-option-button" />
          <label for="backColor">Highlight Color</label>
        </div>
      </div>
		
      <textarea id="text-input" class="typing-area" rows="10" cols="100">${ sessionScope.docText }</textarea>
    </div>
    
    
    <textarea id="myTextarea">Debut texte ...</textarea>
    
    <!--Script -->
    <script src="js/document.js"></script>
  	
	<script>   
		
	const typingArea = document.querySelector(".typing-area");
	let isUserTyping = false;
	
	async function sendText() {
	    let typingText = typingArea.value;
	    console.log("Text : "+typingText);
	    try {
	        isUserTyping = true;
	        const resp = await fetch(document.location.href, {
	            method: "POST",
	            headers: {
	                "Content-Type": "application/x-www-form-urlencoded"
	            },
	            body: "typingText=" + typingText
	        });
	    } catch (error) {
	        console.error("Error:", error);
	    } finally {
	        isUserTyping = false;
	    }
	}
	//typingArea.addEventListener("keyup", sendText);
	typingArea.addEventListener("input", sendText);
	
	async function updateText() {
	    const resp = await fetch(document.location.href)
	    const content = await resp.text();
	    
	    const parser = new DOMParser();
	    const doc = parser.parseFromString(content, 'text/html');
	    const newTextAreaValue = doc.querySelector('.typing-area').value;
	    	
	    // Vérifiez si l'utilisateur est en train de saisir du texte
	    if (!isUserTyping) {
	        typingArea.value = newTextAreaValue;
	    }
	}
	
	function connectToWebsocket(){
		/* Avec l'url de (document.location.href.replace(/^http(.*)/, "ws$1-websocket")), 
		   quand quand on ajoute un paramètre à la requête, cela perture la communication,
		   donc on va ignorer les paramètres
		*/		
		
		// Construction de l'URL de base WebSocket
		const baseUrl = document.location.href.replace(/^http(.*)/, "ws$1");
		
		// Suppression des paramètres d'URL de l'URL de base
		const urlWithoutParams = baseUrl.split("?")[0];
		
		// Connexion WebSocket
		const ws = new WebSocket(urlWithoutParams + "-websocket");

		ws.onopen = function(event){
			document.querySelector('.typing-area').classList.add('connected');
		};
		
		ws.onclose = function(event){
			document.querySelector('.typing-area').classList.remove('connected');
		};
		
		ws.onerror = function(event){
			document.querySelector('.typing-area').classList.remove('connected');
		};
		
		ws.onmessage = function(event){
			updateText();
		}
	}
	connectToWebsocket();    


<%@ include file="footer.html" %>  	
