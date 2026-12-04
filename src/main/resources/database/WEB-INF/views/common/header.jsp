<%--
  header.jsp: the top part of EVERY page (HTML <head> + navigation bar).
  Other pages include it with:   <%@ include file="common/header.jsp" %>
  So the menu is written once, not copied into every page.

  Before including, a page may set:  <c:set var="pageTitle" value="..."/>
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>${empty pageTitle ? 'Mini Shop' : pageTitle} | Mini Shop</title>
    <%-- ${pageContext.request.contextPath} = the app's base URL ("" here).
         Using it means links still work if the app is deployed at /shop. --%>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<header class="navbar">
    <a class="logo" href="${pageContext.request.contextPath}/">&#128722; Mini Shop</a>
    <nav>
        <a href="${pageContext.request.contextPath}/">Products</a>
        <a href="${pageContext.request.contextPath}/cart">
            Cart
            <span class="badge">${empty sessionScope.cart ? 0 : sessionScope.cart.itemCount}</span>
        </a>
    </nav>
</header>
<main class="container">
