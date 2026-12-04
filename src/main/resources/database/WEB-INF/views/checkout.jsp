<%--
  checkout.jsp: customer details form + order summary.

  ${param.email} = the value the user typed last time (request parameter).
  We use <c:out> to print it: c:out "escapes" HTML characters, so if someone
  types <script>...</script> it is shown as text and NOT executed.
  This protects against "XSS" (Cross-Site Scripting) attacks.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="pageTitle" value="Checkout"/>
<%@ include file="common/header.jsp" %>

<h1>Checkout</h1>

<c:if test="${not empty errors}">
    <div class="alert">
        <ul>
            <c:forEach var="e" items="${errors}">
                <li>${e}</li>
            </c:forEach>
        </ul>
    </div>
</c:if>

<div class="checkout">
    <form method="post" action="${pageContext.request.contextPath}/checkout" class="form">
        <h2>Delivery details</h2>

        <label for="customerName">Full name</label>
        <input id="customerName" name="customerName" required value="<c:out value='${param.customerName}'/>">

        <label for="email">Email</label>
        <input id="email" name="email" type="email" required value="<c:out value='${param.email}'/>">

        <label for="phone">Phone</label>
        <input id="phone" name="phone" required placeholder="03xx-xxxxxxx" value="<c:out value='${param.phone}'/>">

        <label for="address">Address</label>
        <textarea id="address" name="address" rows="3" required><c:out value="${param.address}"/></textarea>

        <label for="city">City</label>
        <input id="city" name="city" required value="<c:out value='${param.city}'/>">

        <p class="note">Payment: Cash on Delivery</p>
        <button type="submit" class="btn full">Place order</button>
    </form>

    <div class="summary">
        <h2>Order summary</h2>
        <c:forEach var="item" items="${cart.items}">
            <div class="summary-row">
                <span>${item.product.name} &times; ${item.quantity}</span>
                <span>Rs. <fmt:formatNumber value="${item.lineTotal}" pattern="#,##0"/></span>
            </div>
        </c:forEach>
        <div class="summary-row total">
            <span>Total</span>
            <span>Rs. <fmt:formatNumber value="${cart.total}" pattern="#,##0"/></span>
        </div>
    </div>
</div>

<%@ include file="common/footer.jsp" %>
