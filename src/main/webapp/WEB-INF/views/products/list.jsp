<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Produits</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css">
</head>
<body>
<div class="container">
    <header>
        <h1>📦 Gestion des Produits</h1>
        <nav>
            <a href="${pageContext.request.contextPath}/products">Produits</a>
            <a href="${pageContext.request.contextPath}/categories">Catégories</a>
        </nav>
    </header>

    <div class="toolbar">
        <a href="${pageContext.request.contextPath}/products/new" class="btn btn-primary">+ Nouveau produit</a>
    </div>

    <table class="table">
        <thead>
            <tr><th>#</th><th>Nom</th><th>Prix (DH)</th><th>Catégorie</th><th>Actions</th></tr>
        </thead>
        <tbody>
            <c:choose>
                <c:when test="${empty products}">
                    <tr><td colspan="5" class="empty">Aucun produit enregistré.</td></tr>
                </c:when>
                <c:otherwise>
                    <c:forEach var="p" items="${products}">
                        <tr>
                            <td>${p.id}</td>
                            <td><a href="${pageContext.request.contextPath}/products/${p.id}">${p.name}</a></td>
                            <td>${p.price}</td>
                            <td>${not empty p.category ? p.category.name : '—'}</td>
                            <td class="actions">
                                <a href="${pageContext.request.contextPath}/products/${p.id}/edit"
                                   class="btn btn-sm btn-warning">✏️ Modifier</a>
                                <a href="${pageContext.request.contextPath}/products/${p.id}/delete"
                                   class="btn btn-sm btn-danger"
                                   onclick="return confirm('Supprimer ce produit ?')">🗑️</a>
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
