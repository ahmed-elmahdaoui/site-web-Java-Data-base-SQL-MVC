<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>${appreciation == null ? "Ajouter une Appréciation" : "Modifier une Appréciation"}</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        body {
            background-color: #f0f2f5;
            font-family: Arial, sans-serif;
        }
        .form-container {
            max-width: 600px;
            margin: 50px auto;
            background-color: #fff;
            padding: 20px;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
        }
        .form-container h1 {
            font-size: 24px;
            margin-bottom: 20px;
            color: #1d2129;
            text-align: center;
        }
        .form-container label {
            font-weight: bold;
            color: #4b4f56;
        }
        .form-container input[type="text"],
        .form-container textarea {
            width: 100%;
            padding: 10px;
            margin-bottom: 15px;
            border: 1px solid #ddd;
            border-radius: 4px;
            font-size: 14px;
        }
        .form-container textarea {
            resize: vertical;
            height: 150px;
        }
        .form-container button {
            width: 100%;
            padding: 10px;
            background-color: #1877f2;
            color: #fff;
            border: none;
            border-radius: 4px;
            font-size: 16px;
            cursor: pointer;
        }
        .form-container button:hover {
            background-color: #166fe5;
        }
        .form-container .error-message {
            color: #dc3545;
            font-size: 14px;
            margin-bottom: 15px;
            text-align: center;
        }
    </style>
</head>
<body>
    <div class="form-container">
        <h1>${appreciation == null ? "Ajouter une Appréciation" : "Modifier une Appréciation"}</h1>

        <!-- Affichage des erreurs -->
        <c:if test="${not empty error}">
            <div class="error-message">${error}</div>
        </c:if>

        <!-- Formulaire -->
        <form action="${pageContext.request.contextPath}/livreDor" method="post">
            <input type="hidden" name="action" value="${appreciation == null ? 'insert' : 'update'}">
            <c:if test="${appreciation != null}">
                <input type="hidden" name="id" value="${appreciation.id}">
            </c:if>

            <div class="form-group">
                <label for="titre">Titre :</label>
                <input type="text" id="titre" name="titre" value="${appreciation.titreAppreciation}" required>
            </div>

            <div class="form-group">
                <label for="contenu">Contenu :</label>
                <textarea id="contenu" name="contenu" required>${appreciation.content}</textarea>
            </div>

            <button type="submit">${appreciation == null ? "Publier" : "Mettre à jour"}</button>
        </form>
    </div>
</body>
</html>