<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:choose>
    <c:when test="${not empty result and result.id ne 0}">
        <p>ID : <c:out value="${result.id}" /></p>
        <p>Login : <c:out value="${result.login}" /></p>
    </c:when>
    <c:otherwise>
        <p>Aucun login correspondant.</p>
    </c:otherwise>
</c:choose>