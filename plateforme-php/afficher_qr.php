<?php

$id = filter_input(INPUT_GET, 'id', FILTER_VALIDATE_INT, [
    'options' => ['min_range' => 1],
]);

if ($id === false || $id === null) {
    http_response_code(400);
    exit('Identifiant patient invalide.');
}

$imageName = 'patients-' . $id . '.png';
$imagePath = __DIR__ . '/qr-code/' . $imageName;

if (!is_file($imagePath)) {
    http_response_code(404);
    exit('QR code introuvable.');
}

$imageUrl = 'qr-code/' . $imageName;
?>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>QR code du patient</title>
</head>
<body>
    <img src="<?= htmlspecialchars($imageUrl, ENT_QUOTES, 'UTF-8') ?>" alt="QR code du patient">
</body>
</html>
