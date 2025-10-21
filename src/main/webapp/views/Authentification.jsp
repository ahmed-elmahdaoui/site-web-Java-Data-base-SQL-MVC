<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<title>Login</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f4f4f4;
        margin: 0;
        padding: 0;
    }
    .container {
        max-width: 400px;
        margin: 50px auto;
        background-color: white;
        padding: 20px;
        border-radius: 8px;
        box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
    }
    h2 {
        text-align: center;
        color: #333;
    }
    label {
        font-size: 1rem;
        color: #555;
    }
    input[type="text"], input[type="password"], input[type="checkbox"], input[type="submit"], input[type="reset"] {
        width: 100%;
        padding: 10px;
        margin: 10px 0;
        border: 1px solid #ccc;
        border-radius: 4px;
    }
    input[type="submit"], input[type="reset"] {
        width: 48%;
        display: inline-block;
        background-color: #4CAF50;
        color: white;
        border: none;
        cursor: pointer;
    }
    input[type="submit"]:hover, input[type="reset"]:hover {
        background-color: #45a049;
    }
    .error-message {
        color: red;
        text-align: center;
        font-size: 1rem;
        margin-bottom: 10px;
    }
    .form-actions {
        display: flex;
        justify-content: space-between;
    }
</style>
</head>
<body>

    <div class="container">
        <h2>Connexion</h2>

        <div class="error-message">
            <text>${error}</text>
        </div>

        <form action="${pageContext.request.contextPath}/livreDor" method="post">
            <input type="hidden" name="action" value="login">
            
            <label for="username">Votre login :</label>
            <input name="username" id="username" type="text" required/><br>

            <label for="pwd">Mot de passe :</label>
            <input name="pwd" id="pwd" type="password" required/><br>

            <label for="newAut">Créer un nouveau compte</label>
            <input name="newAut" id="newAut" type="checkbox"/><br>

            <label for="saveAut">Se souvenir de moi</label>
            <input name="saveAut" id="saveAut" type="checkbox"/><br>

            <div class="form-actions">
                <input value="S'inscrire" type="submit"/>
                <input value="Annuler" type="reset"/>
            </div>
        </form>
    </div>

</body>
</html>