<%--@ include file="base.jsp" --%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<% 
	request.setAttribute("titre", "Inscription");
	//boolean erreur = (boolean) request.getAttribute("erreur");
	boolean erreur = (request.getAttribute("erreur") != null) ? (boolean) request.getAttribute("erreur") : false;
%>    
<%@ include file="Header.jsp" %>    
  <div class="columns is-centered mt-4 mr-4 ml-4"> 
    <div class="column is-half">
	  <div class="block">
<%
	  if(erreur) {
%>
	    <article class="message is-danger">
		  <div class="message-header">
		    <p>Erreur</p>
		  </div>
		  <div class="message-body">
		    <p> ${ errMessage } </p>
		  </div> 
		</article>
<%
	  }
%>		
        <form class="box" method="post" action="Inscription">
		  <div class="field">
			<label for="nom" class="label">nom</label>
			
			<div class="control">
<%
			if(erreur){
%>		    
			  <input id="nom" class="input" type="text" name="nom" value="${ param.nom }">
<%
			}else{
%>			    
			  <input id="nom" class="input" type="text" name="nom">	
<% 
			}
%>	
            </div>
		  </div>
		  <div class="field">
			<label for="prenom" class="label">prenom</label>
			
			<div class="control">
<%
			if(erreur){
%>		    
			  <input id="prenom" class="input" type="text" name="prenom" value="${ param.prenom }">
<%
			}else{
%>			    
			  <input id="prenom" class="input" type="text" name="prenom">	
<% 
			}
%>	
            </div>
		  </div>
		  <div class="field">
			<label for="email" class="label">email</label>
			
			<div class="control">
<%
			if(erreur){
%>		    
			  <input id="email" class="input" type="text" name="email" value="${ param.email }">
<%
			}else{
%>			    
			  <input id="email" class="input" type="text" name="email">	
<% 
			}
%>	
            </div>
		  </div>
		  

          <div class="field">
	        <label for="mdp" class="label">mot de passe</label>
			<div class="control">
			  <input id="mdp" class="input" type="password" name="mdp" placeholder="********">
			</div>
		  </div>
		  
		  <div class="field">
			<label for="groupe" class="label">Groupe</label>
			
			<div class="control">
 			  <input type="radio" id="choix-liste-groupes" name="groupe" value="existant" checked onchange="toggleGroupe()">
        	  <label for="choix-liste-groupes">Groupes existants </label>
	          <select id="liste-groupes">
	            <c:forEach var="g" items="${ listeGroupes }"> 
	            	<option value="${ g.nom }">${ g.nom }</option> 
	            </c:forEach>
	          </select><br>
	          
	          <input type="radio" id="choix-new-groupe" name="groupe" value="nouveau" onchange="toggleGroupe()">
		      <label for="choix-new-groupe">Créer un nouveau groupe </label>
		
		      <input type="text" id="new-groupe" name="groupe" style="display: none;">
			  
            </div>
		  </div>
		  <button class="button is-primary" type="submit" onclick="validerGroupe()">Se connecter</button>
		</form>
	  </div>
    </div>
  </div>
  
  <script>
  		// afficher l'input, si on choisit de créer un nouveau groupe
        function toggleGroupe() {
            var newGroupe = document.getElementById('new-groupe');
            newGroupe.style.display = (document.getElementById('choix-new-groupe').checked) ? 'block' : 'none';
        }
		
  		// valider le groupe choisi par l'utilisateur
        function validerGroupe() {
            var groupe;
            var select = document.getElementById('liste-groupes');
            var option = document.createElement('option');
            if (document.getElementById('choix-new-groupe').checked) {
                groupe = document.getElementById('new-groupe').value;
                document.getElementById("choix-new-groupe").value = groupe;
            } else {
                groupe = document.getElementById('liste-groupes').value;
                document.getElementById("choix-liste-groupes").value = groupe;
            }
            
            // ajouter le groupe à la liste de groupes
            option.value = groupe;
            select.add(option);
        }
    </script>
  
<%@ include file="footer.html" %>  			  	