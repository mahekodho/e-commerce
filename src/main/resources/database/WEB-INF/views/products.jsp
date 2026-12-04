<%--
  products.jsp: the HOME page, a grid of all products.

  Data comes from ProductListServlet:  request.setAttribute("products", list)
  Here we read it with Expression Language (EL):  ${products}

  JSTL tags used:
    <c:forEach>          loop over a list
    <fmt:formatNumber>   print 1499.0 as "1,499"
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="pageTitle" value="Products"/>
<%@ include file="common/header.jsp" %>

<h1>Our Products</h1>
<p class="subtitle">${products.size()} products &middot; Cash on delivery all over Pakistan</p>

<div class="product-grid">
    <c:forEach var="p" items="${products}">
        <div class="card">
            <a href="${pageContext.request.contextPath}/product?id=${p.id}">
                <img src="${pageContext.request.contextPath}/${p.image}" alt="${p.name}">
            </a>
            <div class="card-body">
                <span class="category">${p.category}</span>
                <h3><a href="${pageContext.request.contextPath}/product?id=${p.id}">${p.name}</a></h3>
                <p class="price">Rs. <fmt:formatNumber value="${p.price}" pattern="#,##0"/></p>

                <%-- A small form: clicking the button sends a POST to /cart --%>
                <form method="post" action="${pageContext.request.contextPath}/cart">
                    <input type="hidden" name="action" value="add">
                    <input type="hidden" name="productId" value="${p.id}">
                    <input type="hidden" name="quantity" value="1">
                    <button type="submit" class="btn">Add to cart</button>
                </form>
            </div>
        </div>
    </c:forEach>
</div>

<%@ include file="common/footer.jsp" %>
