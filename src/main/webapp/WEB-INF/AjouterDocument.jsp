<%--@ include file="base.jsp" --%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<% 
	request.setAttribute("titre", "AjouterDocument");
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
        <form class="box" method="post" action="AjouterDocument">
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
		  
		 
		  
		  <button class="button is-primary" >Ajouter</button>
		</form>
	  </div>
    </div>
  </div>    

  
<%@ include file="footer.html" %>  			  	