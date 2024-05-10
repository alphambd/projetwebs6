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
                    <label for="nom" class="label">nom</label>

                    <div class="control">
                        <%
                            if (erreur) {
                        %>
                        <input id="nom" class="input" type="text" name="nom" value="${ param.nom }">
                        <%
                        } else {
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
                            if (erreur) {
                        %>
                        <input id="prenom" class="input" type="text" name="prenom" value="${ param.prenom }">
                        <%
                        } else {
                        %>
                        <input id="prenom" class="input" type="text" name="prenom">
                        <%
                            }
                        %>
                    </div>
                </div>
                <div class="field">
                    <label for="pseudo" class="label">pseudo</label>

                    <div class="control">
                        <%
                            if (erreur) {
                        %>
                        <input id="pseudo" class="input" type="text" name="pseudo" value="${ param.pseudo }">
                        <%
                        } else {
                        %>
                        <input id="pseudo" class="input" type="text" name="pseudo">
                        <%
                            }
                        %>
                    </div>
                </div>
                <div class="field">
                    <label for="email" class="label">email</label>

                    <div class="control">
                        <%
                            if (erreur) {
                        %>
                        <input id="email" class="input" type="text" name="email" value="${ param.email }">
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
