<?php

require_once __DIR__ . '/vendor/autoload.php';

use Endroid\QrCode\Builder\Builder;

$id = filter_input(INPUT_GET, 'id', FILTER_VALIDATE_INT, [
    'options' => ['min_range' => 1],
]);

if ($id === false || $id === null) {
    http_response_code(400);
    exit('Identifiant patient invalide.');
}

$host = parse_url('http://' . ($_SERVER['HTTP_HOST'] ?? 'localhost'), PHP_URL_HOST) ?: 'localhost';
$applicationUrl = getenv('PATIENT_APP_BASE_URL') ?: 'http://' . $host . ':8080/QR-patient';
$patientUrl = rtrim($applicationUrl, '/') . '/patient?id=' . rawurlencode((string) $id);
$imageName = 'patients-' . $id . '.png';
$imagePath = __DIR__ . '/qr-code/' . $imageName;
$urlCachePath = $imagePath . '.url';
$cachedUrl = is_file($urlCachePath) ? file_get_contents($urlCachePath) : false;

if (!is_file($imagePath) || $cachedUrl !== $patientUrl) {
    $result = (new Builder(data: $patientUrl, size: 300, margin: 10))->build();
    $result->saveToFile($imagePath);
    if (file_put_contents($urlCachePath, $patientUrl) === false) {
        throw new RuntimeException('Impossible d’enregistrer la destination du QR code.');
    }
}

header('Location: afficher_qr.php?id=' . rawurlencode((string) $id));
exit;