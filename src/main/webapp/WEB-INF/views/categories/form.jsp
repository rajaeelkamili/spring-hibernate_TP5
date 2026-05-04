<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>${empty category.id ? 'Nouvelle catégorie' : 'Modifier catégorie'}</title>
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

    <div class="card">
        <h2>${empty category.id ? 'Nouvelle catégorie' : 'Modifier la catégorie #'.concat(category.id)}</h2>

        <c:set var="action"
               value="${empty category.id
                        ? pageContext.request.contextPath.concat('/categories/save')
                        : pageContext.request.contextPath.concat('/categories/update')}"/>

        <form action="${action}" method="post" class="form">
            <c:if test="${not empty category.id}">
                <input type="hidden" name="id" value="${category.id}">
            </c:if>

            <div class="form-group">
                <label for="name">Nom de la catégorie *</label>
                <input type="text" id="name" name="name" value="${category.name}"
                       required placeholder="Ex : Informatique">
            </div>

            <div class="form-group">
                <label for="description">Description</label>
                <textarea id="description" name="description"
                          rows="3" placeholder="Description optionnelle…">${category.description}</textarea>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">💾 Enregistrer</button>
                <a href="${pageContext.request.contextPath}/categories" class="btn btn-secondary">Annuler</a>
            </div>
        </form>
    </div>
</div>
</body>
</html>
