<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ page import="java.util.ArrayList" %>

<link rel="stylesheet" type="text/css" href="style/listeDocuments.css">
<script src="js/listeDocuments.js"></script>
<%@ include file="Base.jsp" %>


<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<% 
	request.setAttribute("titre", "Liste Document");
	//boolean erreur = (boolean) request.getAttribute("erreur");
	boolean erreur = (request.getAttribute("erreur") != null) ? (boolean) request.getAttribute("erreur") : false;
%>

<div class="d-flex justify-content-between">
    <div class="titre-documents">
        <span class="fs-35 color-secondary">Mes documents</span>
    </div>
    <a href="AjouterDocument">
        <button class="button-nouveau-document bg-primary bold">Nouveau</button>
    </a>
</div>
<div class="document-container">

    <c:forEach var="d" items="${listeDocs}">
        <div class="document">
            <div class="document-info h-75">
                <p class="pt-1 fs-33 bold"> ${d.nom}</p>
                <p class="fs-25">Créé le :<br> <fmt:formatDate value="${d.dateCreation}"
                                                           pattern="dd-MM-yyyy à HH:mm:ss"/></p>
            </div>
            <div class="document-actions">
                    <%-- URL de Modification --%>
                <c:url var="modUrl" value="/ModifierDocument">
                    <c:param name="date" value="${p.dateCreation.time}"/>
                </c:url>
                <a class="" href="${modUrl}">
                    <button class="button-document bg-primary border-0">Modifier</button>
                </a>
                    <%-- URL de suppression --%>
                <c:url var="supUrl" value="/SupprimerDocument">
                    <c:param name="date" value="${p.dateCreation.time}"/>
                </c:url>
                <a class="" href="${supUrl}">
                    <button class="button-document bg-danger border-0">Supprimer</button>
                </a>
            </div>
        </div>
    </c:forEach>
</div>

<div class="titre-documents">
    <span class="fs-35 color-secondary">Documents partagés</span>
</div>
<div class="document-container">
    <c:forEach var="d" items="${listeDocs}">
        <div class="document">
            <div class="document-info h-75">
                <p class="pt-1 fs-33 bold">${d.nom}</p>
                <p class="fs-22">Créé le : <fmt:formatDate value="${d.dateCreation}"
                                                           pattern="dd-MM-yyyy à HH:mm:ss"/></p>
                <p class="fs-25">Propriétaire : d.owner</p>
            </div>
            <div class="document-actions">
                    <%-- URL de Modification --%>
                <c:url var="modUrl" value="/ModifierDocument">
                    <c:param name="date" value="${p.dateCreation.time}"/>
                </c:url>
                <a class="" href="${modUrl}">
                    <button class="button-document bg-primary border-0">Modifier</button>
                </a>
                    <%-- URL de suppression --%>
                <c:url var="supUrl" value="/SupprimerDocument">
                    <c:param name="date" value="${p.dateCreation.time}"/>
                </c:url>
                <a class="" href="${supUrl}">
                    <button class="button-document bg-danger border-0">Supprimer</button>
                </a>
            </div>
        </div>
    </c:forEach>
</div>




