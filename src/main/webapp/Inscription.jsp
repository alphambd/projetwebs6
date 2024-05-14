<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ include file="Base.jsp" %>

<%
    request.setAttribute("titre", "Inscription");
    String errMessage = (String) request.getAttribute("errMessage");

    boolean erreur = request.getAttribute("erreur") != null && (boolean) request.getAttribute("erreur");
%>
<div class="container encart bg-white ">
    <form class="h-100" method="post" action="ListeDocuments">
        <div class="h-50 col-8 mx-auto">
            <div class="row pad-top-40">
                <div class="col">
                    <div class="form-group">
                        <label for="prenom" class="color-secondary">Prenom</label>
                    </div>
                    <div class="form-group">
                        <% if (erreur) { %>
                        <input id="prenom" class="form-control input-p color-secondary bg-grey-3" type="text"
                               name="prenom"
                               value="${ param.prenom }">
                        <% } else { %>
                        <input id="prenom" class="form-control input-p color-secondary bg-grey-3" type="text"
                               name="prenom">
                        <% } %>
                    </div>
                </div>
            </div>
            <div class="row pad-top-40">
                <div class="col">
                    <div class="form-group">
                        <label for="nom" class="color-secondary">Pseudo</label>
                    </div>
                    <div class="form-group">
                        <% if (erreur) { %>
                        <input id="nom" class="form-control input-p color-secondary bg-grey-3" type="text" name="nom"
                               value="${ param.pseudo }">
                        <% } else { %>
                        <input id="nom" class="form-control input-p color-secondary bg-grey-3" type="text" name="nom">
                        <% } %>
                    </div>
                </div>
                <div class="row pad-top-15">
                    <div class="col">
                        <div class="form-group">
                            <label for="email" class="color-secondary">Email</label>
                        </div>
                        <div class="form-group">
                            <% if (erreur) { %>
                            <input id="email" class="form-control input-p color-secondary bg-grey-3" type="text"
                                   name="email"
                                   value="${ param.email }">
                            <% } else { %>
                            <input id="email" class="form-control input-p color-secondary bg-grey-3" type="text"
                                   name="email">
                            <% } %>
                        </div>
                    </div>
                </div>

                <div class="row pad-top-15">
                    <div class="col">
                        <div class="form-group">
                            <label for="mdp" class="color-secondary">Mot de passe</label>
                        </div>
                        <div class="form-group">
                            <input id="mdp" class="form-control input-p color-secondary bg-grey-3" type="password"
                                   name="mdp">
                        </div>
                    </div>
                </div>
                <%--                <label for="groupe" class="label">Groupe</label>--%>

                <%--                <input type="radio" id="choix-liste-groupes" name="groupe" value="existant" checked--%>
                <%--                       onchange="toggleGroupe()">--%>
                <%--                <label for="choix-liste-groupes">Groupes existants </label>--%>
                <%--                <select id="liste-groupes">--%>
                <%--                    <c:forEach var="g" items="${ listeGroupes }">--%>
                <%--                        <option value="${ g.nom }">${ g.nom }</option>--%>
                <%--                    </c:forEach>--%>
                <%--                </select><br>--%>

                <%--                <input type="radio" id="choix-new-groupe" name="groupe" value="nouveau" onchange="toggleGroupe()">--%>
                <%--                <label for="choix-new-groupe">Créer un nouveau groupe </label>--%>

                <%--                <input type="text" id="new-groupe" name="groupe" style="display: none;">--%>

            </div>
        </div>
        <%
            if (erreur) {
        %>
        <article class="message is-danger">
            <div class="message-header">
                <p>Erreur</p>
            </div>
            <div class="message-body">
                <p><%= errMessage %>
                </p>
            </div>
        </article>
        <%
            }
        %>
        <div class="d-flex justify-content-center pad-top-160">
            <button class="button3 bg-primary border-0" onclick="validerGroupe()">S'inscrire</button>
        </div>
    </form>
</div>
