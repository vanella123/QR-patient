<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des patients</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 40px;
            background-color: #f5f5f5;
        }

        h1 {
            color: #333;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            background-color: white;
        }

        th, td {
            padding: 12px;
            border: 1px solid #ddd;
            text-align: left;
        }

        th {
            background-color: #3498db;
            color: white;
        }

        tr:nth-child(even) {
            background-color: #f2f2f2;
        }

        .header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 20px;
        }

        .logout {
            color: #e74c3c;
            font-size: 22px;
            text-decoration: none;
            padding: 10px;
            transition: 0.3s;
        }

        .logout:hover {
            color: #c0392b;
            transform: scale(1.1);
        }
    </style>
</head>

<body>

    <div class="header">
        <h1>Liste des patients</h1>

        <a href="logout"
        class="logout"
        title="Se déconnecter">
            <i class="fa-solid fa-right-from-bracket"></i>
        </a>
    </div>
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Nom</th>
                <th>Prénom</th>
                <th>Date de naissance</th>
                <th>Sexe</th>
                <th>Adresse</th>
                <th>Téléphone</th>
                <th>Email</th>
                <th>Profession</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="patient" items="${patients}">
                <tr>
                    <td>${patient.id}</td>
                    <td>${patient.nom}</td>
                    <td>${patient.prenom}</td>
                    <td>${patient.date_naissance}</td>
                    <td>${patient.sexe}</td>
                    <td>${patient.adresse}</td>
                    <td>${patient.telephone}</td>
                    <td>${patient.email}</td>
                    <td>${patient.profession}</td>
                    <td>
                        <p>
                            <input type="button" onclick="getIdPatient(${patient.id})" value="Voir QR">
                        </p>
                        <p>
                            <a href="detailPatient?id=${patient.id}">Voir détails</a>
                        </p>
                        
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
<script>
    function getIdPatient(id) {
        window.location.href = 'http://' + window.location.hostname
            + ':3000/traitement.php?id=' + encodeURIComponent(id);
        
    }
</script>
</body>
</html>