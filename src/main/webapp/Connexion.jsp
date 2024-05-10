<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<%@ include file="Base.jsp" %>

<%
    request.setAttribute("titre", "Accueil");
    //boolean erreur = (boolean) request.getAttribute("erreur");
    boolean erreur = (request.getAttribute("erreur") != null) ? (boolean) request.getAttribute("erreur") : false;
%>
<div class="columns is-centered mt-4 mr-4 ml-4">

    <div class="column is-half">
        <div class="block">
            <%
                if (erreur) {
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
            <form class="box" method="post" action="">
                <div class="field">
                    <label for="email" class="label">email</label>
                    <div class="control">
                        <%
                            if (erreur) {
                        %>
                        <input id="email" class="input" type="text" name="email"
                               value="<%= request.getParameter("email") %>">
                        <%
                        } else {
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
                <button class="button is-primary">Se connecter</button>
            </form>
        </div>
    </div>
</div>
