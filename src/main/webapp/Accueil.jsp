<%@ include file="base.jsp" %>

<div class="container">
    <!-- Contenu spécifique à cette page -->
    <h1 class="display-4">Contenu de la page enfant</h1>
    <p class="lead">Ce contenu sera affiché dans la section "content" de la page parente.</p>
    <div class="alert alert-success" role="alert">
        Ceci est une alerte Bootstrap !
    </div>
    <button type="button" class="btn btn-primary">Bouton Bootstrap</button>
    <div class="btn-secondary" role="alert">

    <a href="<%=request.getContextPath()%>/ListeDocuments">Lien vers ListeDocuments</a>
    </div>

</div>