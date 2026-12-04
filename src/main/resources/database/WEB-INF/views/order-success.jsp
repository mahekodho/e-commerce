<%-- order-success.jsp: "Thank you" page. ${order} was loaded from the DATABASE. --%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="pageTitle" value="Order placed"/>
<%@ include file="common/header.jsp" %>

<div class="success">
    <div class="tick">&#10004;</div>
    <h1>Thank you, <c:out value="${order.customerName}"/>!</h1>
    <p>Your order <strong>#${order.id}</strong> has been placed and saved in the database.</p>
</div>

<div class="checkout">
    <div class="summary">
        <h2>Order #${order.id}</h2>
        <p><strong>Date:</strong> ${order.createdAt}</p>
        <p><strong>Status:</strong> ${order.status}</p>
        <p><strong>Email:</strong> <c:out value="${order.email}"/></p>
        <p><strong>Phone:</strong> <c:out value="${order.phone}"/></p>
        <p><strong>Deliver to:</strong> <c:out value="${order.address}"/>, <c:out value="${order.city}"/></p>
    </div>

    <div class="summary">
        <h2>Items</h2>
        <c:forEach var="item" items="${order.items}">
            <div class="summary-row">
                <span>${item.productName} &times; ${item.quantity}</span>
                <span>Rs. <fmt:formatNumber value="${item.lineTotal}" pattern="#,##0"/></span>
            </div>
        </c:forEach>
        <div class="summary-row total">
            <span>Total (Cash on Delivery)</span>
            <span>Rs. <fmt:formatNumber value="${order.totalAmount}" pattern="#,##0"/></span>
        </div>
    </div>
</div>

<div class="actions center">
    <a class="btn" href="${pageContext.request.contextPath}/">Continue shopping</a>
</div>

<%@ include file="common/footer.jsp" %>
