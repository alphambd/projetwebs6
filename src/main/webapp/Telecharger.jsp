<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Download Page</title>
</head>
<body>

    <textarea id="downloadTextArea">Contenu à télécharger ... </textarea>
    <button onclick="downloadText()">Télécharger</button>

    <script>
    function downloadText() {
        // Étape 1: Récupérer le contenu du <textarea>
        const content = document.getElementById('downloadTextArea').value;

        // Étape 2: Créer un objet Blob avec le contenu
        const blob = new Blob([content], { type: 'text/plain' });

        // Étape 3: Créer un lien <a> pour le téléchargement
        const link = document.createElement('a');

        // Étape 4: Spécifier l'URL du Blob en tant que lien href
        link.href = window.URL.createObjectURL(blob);

        // Étape 5: Spécifier le nom du fichier à télécharger
        link.download = 'textfile.txt';

        // Étape 6: Ajouter le lien au corps du document (temporairement)
        document.body.appendChild(link);

        // Étape 7: Déclencher le clic sur le lien pour démarrer le téléchargement
        link.click();

        // Étape 8: Retirer le lien du corps du document
        document.body.removeChild(link);
    }

    </script>

</body>
</html>
