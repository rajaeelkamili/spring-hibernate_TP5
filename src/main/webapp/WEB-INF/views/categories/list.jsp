<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Catégories</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css">
</head>
<body>
<div class="container">
    <header>
        <h1>🗂️ Gestion des Catégories</h1>
        <nav>
            <a href="${pageContext.request.contextPath}/products">Produits</a>
            <a href="${pageContext.request.contextPath}/categories">Catégories</a>
        </nav>
    </header>

    <div class="toolbar">
        <a href="${pageContext.request.contextPath}/categories/new" class="btn btn-primary">+ Nouvelle catégorie</a>
    </div>

    <table class="table">
        <thead>
            <tr><th>#</th><th>Nom</th><th>Description</th><th>Actions</th></tr>
        </thead>
        <tbody>
            <c:choose>
                <c:when test="${empty categories}">
                    <tr><td colspan="4" class="empty">Aucune catégorie enregistrée.</td></tr>
                </c:when>
                <c:otherwise>
                    <c:forEach var="cat" items="${categories}">
                        <tr>
                            <td>${cat.id}</td>
                            <td>${cat.name}</td>
                            <td>${cat.description}</td>
                            <td class="actions">
                                <a href="${pageContext.request.contextPath}/categories/${cat.id}/edit"
                                   class="btn btn-sm btn-warning">✏️ Modifier</a>
                                <a href="${pageContext.request.contextPath}/categories/${cat.id}/delete"
                                   class="btn btn-sm btn-danger"
                                   onclick="return confirm('Supprimer cette catégorie ?')">🗑️</a>
                            </td>
                        </tr>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
        </tbody>
    </table>
</div>
</body>
</html>
