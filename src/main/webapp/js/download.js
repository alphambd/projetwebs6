function downloadText(id, content) {
	console.log("Content to download:", content);
    const decodedContent = decodeURIComponent(content);
    console.log("Decoded Content:", decodedContent);
    
    // Créer un div temporaire pour manipuler le contenu HTML
    const tempDiv = document.createElement('div');
    tempDiv.innerHTML = content;

    // Récupérer le texte HTML brut
    const htmlContent = tempDiv.innerHTML;

    // Créer un objet Blob avec le contenu HTML
    const blob = new Blob([htmlContent], { type: 'text/html' });

    // Créer un lien <a> pour le téléchargement
    const link = document.createElement('a');

    // Spécifier l'URL du Blob en tant que lien href
    link.href = window.URL.createObjectURL(blob);

    // Spécifier le nom du fichier à télécharger
    link.download = 'Document' + id + '.html';

    // Ajouter le lien au corps du document (temporairement)
    document.body.appendChild(link);

    // Déclencher le clic sur le lien pour démarrer le téléchargement
    link.click();

    // Retirer le lien du corps du document
    document.body.removeChild(link);
}
