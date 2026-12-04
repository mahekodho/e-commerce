<%--
  error.jsp: shown for 404 (not found) and 500 (server error), see web.xml.
  isErrorPage="true" gives access to the error details.
--%>
<%@ page contentType="text/html;charset=UTF-8" isErrorPage="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Error"/>
<%@ include file="common/header.jsp" %>

<div class="empty">
    <c:choose>
        <c:when test="${pageContext.errorData.statusCode == 404}">
            <h1>404 &ndash; Page not found</h1>
            <p>Sorry, we could not find what you were looking for.</p>
        </c:when>
        <c:otherwise>
            <h1>Something went wrong</h1>
            <p>Please try again. (Details are printed in the terminal where the server runs.)</p>
        </c:otherwise>
    </c:choose>
    <a class="btn" href="${pageContext.request.contextPath}/">Back to the shop</a>
</div>

<%@ include file="common/footer.jsp" %>
