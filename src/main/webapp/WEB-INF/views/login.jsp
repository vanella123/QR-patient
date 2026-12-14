<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Connexion</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/ressources/style.css">
</head>
<body>
    <main class="login-container">
        <form class="login-form" method="post" action="login">
            <h1>Connexion</h1>

            <label for="login">Login</label>
            <input id="login" name="login" type="text" autocomplete="username" required>

            <label for="motDePasse">Mot de passe</label>
            <input id="motDePasse" name="mdp" type="password" autocomplete="current-password" required>

            <button type="submit">Se connecter</button>
        </form>
    </main>
</body>
</html>
