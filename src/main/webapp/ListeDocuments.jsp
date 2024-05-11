<%@ page language="java" contentType="text/html; charset=UTF-8"
		 pageEncoding="UTF-8" %>
<%@ page import="java.util.ArrayList" %>

<link rel="stylesheet" type="text/css" href="style/listeDocuments.css">
<script src="js/listeDocuments.js"></script>
<%@ include file="Base.jsp" %>


<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<% 
	request.setAttribute("titre", "Liste de tâches");
    //boolean erreur = (boolean) request.getAttribute("erreur");
    boolean erreur = (request.getAttribute("erreur") != null) ? (boolean) request.getAttribute("erreur") : false;
%>


<div class="document-container">
	<c:forEach var="d" items="${listeDocs}">
		<div class="document">
			<div class="document-info">
				<p><strong>Id Groupe:</strong> ${d.idGroupe}</p>
				<p><strong>Nom:</strong> ${d.nom}</p>
				<p><strong>Date création:</strong> <fmt:formatDate value="${d.dateCreation}" pattern="dd-MM-yyyy HH:mm:ss"/></p>
			</div>
			<div class="document-actions">
					<%-- URL de Modification --%>
				<c:url var="modUrl" value="/ModifierDocument">
					<c:param name="date" value="${p.dateCreation.time}"/>
				</c:url>
				<a href="${modUrl}">modifier</a>

					<%-- URL de suppression --%>
				<c:url var="supUrl" value="/SupprimerDocument">
					<c:param name="date" value="${p.dateCreation.time}"/>
				</c:url>
				<a href="${supUrl}">supprimer</a>
			</div>
		</div>
	</c:forEach>
</div>




