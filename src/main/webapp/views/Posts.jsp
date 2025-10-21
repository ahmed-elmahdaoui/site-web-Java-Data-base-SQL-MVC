<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Liste des Appréciations</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        body {
            background-color: #f0f2f5;
            font-family: Arial, sans-serif;
        }
        .container {
            max-width: 800px;
            margin: 20px auto;
        }
        .post-card {
            background-color: #fff;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
            margin-bottom: 20px;
            padding: 20px;
        }
        .post-header {
            display: flex;
            align-items: center;
            margin-bottom: 15px;
        }
        .post-header img {
            width: 40px;
            height: 40px;
            border-radius: 50%;
            margin-right: 10px;
        }
        .post-header h5 {
            margin: 0;
            font-size: 16px;
            font-weight: bold;
        }
        .post-header small {
            color: #606770;
            font-size: 14px;
        }
        .post-content {
            margin-bottom: 15px;
        }
        .post-content h4 {
            margin: 0 0 10px 0;
            font-size: 18px;
            color: #1d2129;
        }
        .post-content p {
            margin: 0;
            font-size: 14px;
            color: #4b4f56;
        }
        .post-actions {
            display: flex;
            gap: 10px;
        }
        .post-actions a {
            text-decoration: none;
            color: #fff;
            padding: 5px 10px;
            border-radius: 4px;
            font-size: 14px;
        }
        .post-actions .btn-warning {
            background-color: #ffc107;
        }
        .post-actions .btn-danger {
            background-color: #dc3545;
        }
        .add-post-btn {
            margin-bottom: 20px;
        }
    </style>
</head>
<body>
<div class="container">
    <h1 class="my-4">Liste des Appréciations</h1>
    <p>Vous êtes connecté en tant que : <strong>${user.nom}</strong></p>
	<a href="${pageContext.request.contextPath}/livreDor?action=logout" class="btn btn-primary add-post-btn">deconnecte</a>
    <a href="${pageContext.request.contextPath}/livreDor?action=new" class="btn btn-primary add-post-btn">Ajouter une nouvelle appréciation</a>


    <c:forEach var="appreciation" items="${appreciations}">
        <div class="post-card">
            <div class="post-header">
                <img src="https://th.bing.com/th/id/OIP.liH3xjN_-lcFn16HdkWsawHaHa?pid=ImgDet&w=184&h=184&c=7&dpr=1.3" alt="Profil">
                <div>
                    <h5>${appreciation.auteur}</h5>
                    <small>Publié le : ${appreciation.datePublication}</small>
                    <c:if test="${appreciation.dateModification != null}">
                        <br><small>Modifié le : ${appreciation.dateModification}</small>
                    </c:if>
                </div>
            </div>
            <div class="post-content">
                <h4>${appreciation.titreAppreciation}</h4>
                <p>${appreciation.content}</p>
            </div>
            <div class="post-actions">
                <a href="${pageContext.request.contextPath}/livreDor?action=edit&id=${appreciation.id}" class="btn btn-warning">Modifier</a>
                <a href="${pageContext.request.contextPath}/livreDor?action=delete&id=${appreciation.id}" class="btn btn-danger">Supprimer</a>
            </div>
        </div>
    </c:forEach>
</div>
</body>
</html>