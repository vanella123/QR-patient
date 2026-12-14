<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Informations du patient</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 40px auto;
            max-width: 760px;
            padding: 0 20px;
            background: #f5f5f5;
            color: #333;
        }

        main {
            padding: 24px;
            background: white;
            border-radius: 8px;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
        }

        h1 {
            margin-top: 0;
            color: #2471a3;
        }

        dl {
            display: grid;
            grid-template-columns: minmax(150px, 1fr) 2fr;
            gap: 12px;
        }

        dt {
            font-weight: bold;
        }

        dd {
            margin: 0;
            overflow-wrap: anywhere;
        }

        .error {
            color: #c0392b;
        }
    </style>
</head>
<body>
<main>
    <h1>Informations du patient</h1>
    <c:choose>
        <c:when test="${not empty erreur}">
            <p class="error"><c:out value="${erreur}"/></p>
        </c:when>
        <c:when test="${not empty patient}">
            <dl>
                <dt>ID</dt><dd><c:out value="${patient.id}"/></dd>
                <dt>Nom</dt><dd><c:out value="${patient.nom}"/></dd>
                <dt>Prénom</dt><dd><c:out value="${patient.prenom}"/></dd>
                <dt>Date de naissance</dt><dd><c:out value="${patient.date_naissance}"/></dd>
                <dt>Sexe</dt><dd><c:out value="${patient.sexe}"/></dd>
                <dt>Adresse</dt><dd><c:out value="${patient.adresse}"/></dd>
                <dt>Téléphone</dt><dd><c:out value="${patient.telephone}"/></dd>
                <dt>Email</dt><dd><c:out value="${patient.email}"/></dd>
                <dt>Profession</dt><dd><c:out value="${patient.profession}"/></dd>
            </dl>
        </c:when>
        <c:otherwise>
            <p class="error">Aucune information patient disponible.</p>
        </c:otherwise>
    </c:choose>
</main>
</body>
</html>
