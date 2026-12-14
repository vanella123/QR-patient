<?php

require_once __DIR__ . '/vendor/autoload.php';

use Endroid\QrCode\Builder\Builder;
use Endroid\QrCode\Writer\PngWriter;
use Endroid\QrCode\Encoding\Encoding;
use Endroid\QrCode\ErrorCorrectionLevel\ErrorCorrectionLevelHigh;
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
        data: 'https://localhost:8000/QR-patient/patient' . $id ,
        encoding : new Encoding('UTF-8') , 
        errorCorrectionLevel : new ErrorCorrectionLevelHigh() ,
        size : 300 ,
        margin : 10 , 
        roundBlockSizeMode : \Endroid\QrCode\RoundBlockSizeMode\RoundBlockSizeModeMargin()
    );
    $qr = $builder->build() ; 
    $qr->saveToFile($imagePath) ;
}

header('Location: https://localhost:3000/plateforme-php/afficher_qr.php?id=' . rawurlencode((string) $id));
exit;