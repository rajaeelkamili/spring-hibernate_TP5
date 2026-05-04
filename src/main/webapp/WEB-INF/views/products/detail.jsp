<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>${product.name}</title>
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

    <div class="card">
        <h2>Détail — ${product.name}</h2>
        <table class="detail-table">
            <tr><th>ID</th><td>${product.id}</td></tr>
            <tr><th>Nom</th><td>${product.name}</td></tr>
            <tr><th>Prix</th><td>${product.price} DH</td></tr>
            <tr><th>Catégorie</th><td>${not empty product.category ? product.category.name : '—'}</td></tr>
        </table>
        <div class="form-actions">
            <a href="${pageContext.request.contextPath}/products/${product.id}/edit"
               class="btn btn-warning">✏️ Modifier</a>
            <a href="${pageContext.request.contextPath}/products" class="btn btn-secondary">← Retour</a>
        </div>
    </div>
</div>
</body>
</html>
