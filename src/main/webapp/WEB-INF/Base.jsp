<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>


<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>

<head>
    <title>EditANE</title>
    <base href="${pageContext.request.contextPath}/">

    <%-- css pour bootstrap --%>
    <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
    <%--  --%>
    <link rel="stylesheet" type="text/css" href="../style/base.css">
    <link rel="stylesheet" type="text/css" href="../style/colors.css">
    <link rel="stylesheet" type="text/css" href="../style/button.css">
    <link rel="stylesheet" type="text/css" href="../style/padding.css">
    <link rel="stylesheet" type="text/css" href="../style/fontSize.css">


</head>

<body class="bg-secondary">
<jsp:include page="Header.jsp"/>
<%-- js pour bootstrap et jquery --%>
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
<script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
<%--  --%>

</body>

</html>