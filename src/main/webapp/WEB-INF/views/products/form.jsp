<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>${empty product.id ? 'Nouveau produit' : 'Modifier produit'}</title>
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
        <h2>${empty product.id ? 'Nouveau produit' : 'Modifier le produit #'.concat(product.id)}</h2>

        <c:set var="action"
               value="${empty product.id
                        ? pageContext.request.contextPath.concat('/products/save')
                        : pageContext.request.contextPath.concat('/products/update')}"/>

        <form action="${action}" method="post" class="form">
            <c:if test="${not empty product.id}">
                <input type="hidden" name="id" value="${product.id}">
            </c:if>

            <div class="form-group">
                <label for="name">Nom du produit *</label>
                <input type="text" id="name" name="name" value="${product.name}"
                       required placeholder="Ex : Ordinateur portable">
            </div>

            <div class="form-group">
                <label for="price">Prix (DH) *</label>
                <input type="number" id="price" name="price" value="${product.price}"
                       step="0.01" min="0" required placeholder="Ex : 1500.00">
            </div>

            <div class="form-group">
                <label for="categoryId">Catégorie</label>
                <select id="categoryId" name="categoryId">
                    <option value="">-- Aucune catégorie --</option>
                    <c:forEach var="cat" items="${categories}">
                        <option value="${cat.id}"
                            ${not empty product.category and product.category.id == cat.id ? 'selected' : ''}>
                            ${cat.name}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">💾 Enregistrer</button>
                <a href="${pageContext.request.contextPath}/products" class="btn btn-secondary">Annuler</a>
            </div>
        </form>
    </div>
</div>
</body>
</html>
