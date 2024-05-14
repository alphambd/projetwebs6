<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.example.projetweb.Utilisateur" %>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %> 
<%
	Utilisateur u = (Utilisateur) session.getAttribute("utilisateur");
	String docText = (String) session.getAttribute("docText");
	if (docText == null) {
	    docText = ""; // Par défaut, définissez une chaîne vide si docText est nul
	}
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
		
      <%-- 
      <textarea id="text-input" class="typing-area" rows="10" cols="100">${ sessionScope.docText }</textarea>
      <div id="text-input" class="typing-area" contenteditable="true">${ sessionScope.docText }</div>
      --%>
      
      <div id="text-input" class="typing-area" contenteditable="true"><%= docText %></div>
      
    </div>
    
    
    <!--Script -->
    <script src="js/format.js"></script>
  	
	<script>
        const textInput = document.getElementById("text-input");
        let isUserTyping = false;

        function getCaretPosition(element) {
            let caretOffset = 0;
            const doc = element.ownerDocument || element.document;
            const win = doc.defaultView || doc.parentWindow;
            const sel = win.getSelection();
            if (sel.rangeCount > 0) {
                const range = sel.getRangeAt(0);
                const preCaretRange = range.cloneRange();
                preCaretRange.selectNodeContents(element);
                preCaretRange.setEnd(range.endContainer, range.endOffset);
                caretOffset = preCaretRange.toString().length;
            }
            return caretOffset;
        }

        function setCaretPosition(element, offset) {
            const doc = element.ownerDocument || element.document;
            const win = doc.defaultView || doc.parentWindow;
            const range = doc.createRange();
            const sel = win.getSelection();
            let charIndex = 0, nodeStack = [element], node, foundStart = false, stop = false;

            while (!stop && (node = nodeStack.pop())) {
                if (node.nodeType === 3) {
                    const nextCharIndex = charIndex + node.length;
                    if (!foundStart && offset >= charIndex && offset <= nextCharIndex) {
                        range.setStart(node, offset - charIndex);
                        range.setEnd(node, offset - charIndex);
                        stop = true;
                    }
                    charIndex = nextCharIndex;
                } else {
                    let i = node.childNodes.length;
                    while (i--) {
                        nodeStack.push(node.childNodes[i]);
                    }
                }
            }

            sel.removeAllRanges();
            sel.addRange(range);
        }

        textInput.addEventListener("keydown", function(event) {
            if (event.key === "Enter") {
                event.preventDefault(); // Empêche le comportement par défaut (insertion de `<br>`)
                insertLineBreak();
            }
        });

        function insertLineBreak() {
            const selection = window.getSelection();
            if (!selection.rangeCount) return;

            const range = selection.getRangeAt(0);
            const br = document.createElement("br");
            range.deleteContents();
            range.insertNode(br);
            range.setStartAfter(br);
            range.setEndAfter(br);
            selection.removeAllRanges();
            selection.addRange(range);
        }

        async function sendText() {
            const typingText = textInput.innerHTML; // Utiliser innerHTML pour conserver la mise en forme
            const caretPosition = getCaretPosition(textInput);
            try {
                isUserTyping = true;
                const resp = await fetch(document.location.href, {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/x-www-form-urlencoded"
                    },
                    body: "typingText=" + encodeURIComponent(typingText)
                });
            } catch (error) {
                console.error("Error:", error);
            } finally {
                setCaretPosition(textInput, caretPosition);
                isUserTyping = false;
            }
        }

        textInput.addEventListener("input", sendText);

        async function updateText() {
            const resp = await fetch(document.location.href);
            const content = await resp.text();

            const parser = new DOMParser();
            const doc = parser.parseFromString(content, 'text/html');
            const newTextAreaValue = doc.querySelector('.typing-area').innerHTML; // Utiliser innerHTML ici

            if (!isUserTyping) {
                const caretPosition = getCaretPosition(textInput);
                textInput.innerHTML = newTextAreaValue;
                setCaretPosition(textInput, caretPosition);
            }
        }

        function connectToWebsocket() {
            const baseUrl = document.location.href.replace(/^http(.*)/, "ws$1");
            const urlWithoutParams = baseUrl.split("?")[0];
            const ws = new WebSocket(urlWithoutParams + "-websocket");

            ws.onopen = function(event) {
                textInput.classList.add('connected');
            };
            
            ws.onclose = function(event) {
                textInput.classList.remove('connected');
            };
            
            ws.onerror = function(event) {
                textInput.classList.remove('connected');
            };
            
            ws.onmessage = function(event) {
                updateText();
            }
        }
        connectToWebsocket();
    </script>
    
    
 

<%@ include file="footer.html" %>  	
