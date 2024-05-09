<%--
<%@ include file="base.jsp" %>

<div class="container">
    <!-- Contenu spÃ©cifique Ã  cette page -->
    <h1 class="display-4">liste de Documents</h1>
    <div class="alert alert-success" role="alert">
        Ceci est une alerte Bootstrap !
    </div>
</div>
--%> 

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>


<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<% 
	request.setAttribute("titre", "Liste de tâches");
    //boolean erreur = (boolean) request.getAttribute("erreur");
    boolean erreur = (request.getAttribute("erreur") != null) ? (boolean) request.getAttribute("erreur") : false;
%>    

<%-- Inclure le header --%>
<%@ include file="Header.jsp" %>   
	
	
	<table class="table is-striped">
		<tr>
			<th>Id Groupe</th>
			<th>Nom</th>
			<th>Date création</th>
			<th>Modifier</th>
			<th>Supprimer</th>
		</tr>
		
		<c:forEach var="d" items="${listeDocs}">
  			<tr>
  				<td>${d.idGroupe}</td> 
  				<td>${d.nom}</td>  
  				<td><fmt:formatDate value="${d.dateCreation}" pattern="dd-MM-yyyy HH:mm:ss"/></td>
  				  				
  				<%-- URL de Modification --%>
  				<td>
  					<c:url var = "modUrl" value="/ModifierDocument">
  						<c:param name="date" value="${p.dateCreation.time}"/>
  					</c:url>
  					<a href="${modUrl}">modifier</a>
  				</td>
  				
  				<%-- URL de suppression --%>
  				<td>
  					<c:url var = "supUrl" value="/SupprimerDocument">
  						<c:param name="date" value="${p.dateCreation.time}"/>
  					</c:url>
  					<a href="${supUrl}">supprimer</a>
  				</td>
  			</tr>
  		</c:forEach>
		
	</table>
		
  		


<%@ include file="footer.html" %>  	