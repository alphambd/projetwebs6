<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ include file="Base.jsp" %>

<%
    request.setAttribute("titre", "Accueil");
    String errMessage = (String) request.getAttribute("errMessage");

    boolean erreur = request.getAttribute("erreur") != null && (boolean) request.getAttribute("erreur");
%>
<div class="container encart bg-white ">
    <form class="h-100" method="post" action="">
        <div class="h-50 col-8 mx-auto">
            <div class="row pad-top-40">
                <div class="col">
                    <div class="form-group">
                        <label for="pseudo" class="color-secondary">Pseudo</label>
                    </div>
                    <div class="form-group">
                        <% if (erreur) { %>
                        <input id="pseudo" class="form-control input-p color-secondary bg-grey-3" type="text" name="pseudo"
                               value="${ param.pseudo }">
                        <% } else { %>
                        <input id="pseudo" class="form-control input-p color-secondary bg-grey-3" type="text" name="pseudo">
                        <% } %>
                    </div>
                </div>
            </div>
            <div class="row pad-top-15">
                <div class="col">
                    <div class="form-group">
                        <label for="email" class="color-secondary">Email</label>
                    </div>
                    <div class="form-group">
                        <% if (erreur) { %>
                        <input id="email" class="form-control input-p color-secondary bg-grey-3" type="text" name="email"
                               value="${ param.email }">
                        <% } else { %>
                        <input id="email" class="form-control input-p color-secondary bg-grey-3" type="text" name="email">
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
                        <input id="mdp" class="form-control input-p color-secondary bg-grey-3" type="password" name="mdp">
                    </div>
                </div>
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
            <button class="button3 bg-primary border-0">S'inscrire</button>
        </div>
    </form>
</div>
