<?php

require_once __DIR__ . '/vendor/autoload.php';

use Endroid\QrCode\Builder\Builder;
use Endroid\QrCode\Writer\PngWriter;
use Endroid\QrCode\Encoding\Encoding;
use Endroid\QrCode\RoundBlockSizeMode;
use Endroid\QrCode\ErrorCorrectionLevel;
if(isset($_GET['id'])){
    $id = $_GET['id'] ; 
} else {
    http_response_code(400);
    exit('Identifiant patient manquant.');
}

$imageName = 'patients-' . $id . '.png';
$imagePath = __DIR__ . '/qr-code/' . $imageName;
if (!file_exists($imagePath)){
    $builder = new Builder(
        writer: new PngWriter(),
        data: 'http://10.62.231.155:8080/QR-patient/patient?id=' . $id ,
        encoding : new Encoding('UTF-8') , 
        errorCorrectionLevel : ErrorCorrectionLevel::Low ,
        size : 300 ,
        margin : 10 , 
        roundBlockSizeMode :RoundBlockSizeMode::Margin 
    );
    $qr = $builder->build() ; 
    $qr->saveToFile($imagePath) ;
}

header('Location: afficher_qr.php?id=' . rawurlencode((string) $id));
exit;
