<%-- cart.jsp: the shopping cart. Data: ${cart} (a Cart object from the session). --%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="pageTitle" value="Your Cart"/>
<%@ include file="common/header.jsp" %>

<h1>Your Cart</h1>

<%-- <c:choose> works like if / else if / else --%>
<c:choose>
    <%-- "empty" is an EL keyword: true for null, "" or an empty list --%>
    <c:when test="${empty cart.items}">
        <div class="empty">
            <p>Your cart is empty.</p>
            <a class="btn" href="${pageContext.request.contextPath}/">Start shopping</a>
        </div>
    </c:when>

    <c:otherwise>
        <table class="table">
            <thead>
            <tr>
                <th>Product</th>
                <th>Price</th>
                <th>Quantity</th>
                <th>Total</th>
                <th></th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="item" items="${cart.items}">
                <tr>
                    <td class="product-cell">
                        <img src="${pageContext.request.contextPath}/${item.product.image}" alt="">
                        ${item.product.name}
                    </td>
                    <td>Rs. <fmt:formatNumber value="${item.product.price}" pattern="#,##0"/></td>
                    <td>
                        <form method="post" action="${pageContext.request.contextPath}/cart" class="inline-form">
                            <input type="hidden" name="action" value="update">
                            <input type="hidden" name="productId" value="${item.product.id}">
                            <input type="number" name="quantity" value="${item.quantity}" min="0" max="99">
                            <button type="submit" class="btn small light">Update</button>
                        </form>
                    </td>
                    <td>Rs. <fmt:formatNumber value="${item.lineTotal}" pattern="#,##0"/></td>
                    <td>
                        <form method="post" action="${pageContext.request.contextPath}/cart">
                            <input type="hidden" name="action" value="remove">
                            <input type="hidden" name="productId" value="${item.product.id}">
                            <button type="submit" class="btn small danger">Remove</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
            <tfoot>
            <tr>
                <td colspan="3"><strong>Total (${cart.itemCount} items)</strong></td>
                <td colspan="2"><strong>Rs. <fmt:formatNumber value="${cart.total}" pattern="#,##0"/></strong></td>
            </tr>
            </tfoot>
        </table>

        <div class="actions">
            <a class="btn light" href="${pageContext.request.contextPath}/">&larr; Continue shopping</a>
            <a class="btn" href="${pageContext.request.contextPath}/checkout">Checkout &rarr;</a>
        </div>
    </c:otherwise>
</c:choose>

<%@ include file="common/footer.jsp" %>
