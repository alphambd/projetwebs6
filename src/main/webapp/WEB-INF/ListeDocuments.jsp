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

<%-- Inclure le header --%>
<%@ include file="Header.jsp" %>    
	
	
	<table class="table is-striped">
		<tr>
			<th>Nom</th>
			<th>Groupe</th>
			<th>Date création</th>
			<th>Modifier</th>
			<th>Supprimer</th>
		</tr>
		 
		<c:forEach var="d" items="${listeDocs}">
  			<tr>
  				<td>${d.nom}</td> 
  				<td>${d.groupe}</td>  
  				<td><fmt:formatDate value="${d.dateCreation}" pattern="dd-MM-yyyy HH:mm:ss"/></td>
  				  				
  				<%-- URL de Modification --%>
  				<td>
  					<c:url var = "modUrl" value="/Document">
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