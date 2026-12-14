<?php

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

header('Location: ' . $patientUrl);
exit;
