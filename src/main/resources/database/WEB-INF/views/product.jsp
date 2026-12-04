<%-- product.jsp: details of ONE product. Data: ${product} from ProductDetailServlet. --%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="pageTitle" value="${product.name}"/>
<%@ include file="common/header.jsp" %>

<a class="back" href="${pageContext.request.contextPath}/">&larr; Back to products</a>

<div class="product-detail">
    <img src="${pageContext.request.contextPath}/${product.image}" alt="${product.name}">

    <div>
        <span class="category">${product.category}</span>
        <h1>${product.name}</h1>
        <p class="price big">Rs. <fmt:formatNumber value="${product.price}" pattern="#,##0"/></p>
        <p>${product.description}</p>

        <form method="post" action="${pageContext.request.contextPath}/cart" class="inline-form">
            <input type="hidden" name="action" value="add">
            <input type="hidden" name="productId" value="${product.id}">
            <label for="qty">Quantity</label>
            <input id="qty" type="number" name="quantity" value="1" min="1" max="99">
            <button type="submit" class="btn">Add to cart</button>
        </form>
    </div>
</div>

<%@ include file="common/footer.jsp" %>
