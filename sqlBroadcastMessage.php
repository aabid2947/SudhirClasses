<?php
include 'dbConfig.php';
ini_set('display_errors', 1);
ini_set('display_startup_errors', 1);
error_reporting(E_ALL);
session_start();
$BranchID = isset($_SESSION['branch']) ? $_SESSION['branch'] : 0;
$user_id = isset($_SESSION['user_id']) ? $_SESSION['user_id'] : 0;
$year_id = isset($_SESSION['educational_year']) ? $_SESSION['educational_year'] : 0;

$action = isset($_POST['action']) ? $_POST['action'] : '';

// Firebase Configuration - Update paths and project ID
define('FIREBASE_PROJECT_ID', 'sudhir-classes-c0fce');
define('FIREBASE_SERVICE_ACCOUNT_PATH', __DIR__ . '/firebase-service-account.json'); // Update this path

// Function to get OAuth2 access token for FCM v1 API
function getFCMAccessToken() {
    $serviceAccount = json_decode(file_get_contents(FIREBASE_SERVICE_ACCOUNT_PATH), true);
    
    $now = time();
    $jwtHeader = json_encode(['alg' => 'RS256', 'typ' => 'JWT']);
    $jwtPayload = json_encode([
        'iss' => $serviceAccount['client_email'],
        'scope' => 'https://www.googleapis.com/auth/firebase.messaging',
        'aud' => 'https://oauth2.googleapis.com/token',
        'exp' => $now + 3600,
        'iat' => $now
    ]);
    
    $headerEncoded = str_replace(['+', '/', '='], ['-', '_', ''], base64_encode($jwtHeader));
    $payloadEncoded = str_replace(['+', '/', '='], ['-', '_', ''], base64_encode($jwtPayload));
    
    $signatureInput = $headerEncoded . "." . $payloadEncoded;
    $privateKey = $serviceAccount['private_key'];
    
    openssl_sign($signatureInput, $signature, $privateKey, 'SHA256');
    $signatureEncoded = str_replace(['+', '/', '='], ['-', '_', ''], base64_encode($signature));
    
    $jwt = $signatureInput . "." . $signatureEncoded;
    
    // Exchange JWT for access token
    $tokenUrl = 'https://oauth2.googleapis.com/token';
    $postData = [
        'grant_type' => 'urn:ietf:params:oauth:grant-type:jwt-bearer',
        'assertion' => $jwt
    ];
    
    $ch = curl_init();
    curl_setopt($ch, CURLOPT_URL, $tokenUrl);
    curl_setopt($ch, CURLOPT_POST, true);
    curl_setopt($ch, CURLOPT_POSTFIELDS, http_build_query($postData));
    curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
    curl_setopt($ch, CURLOPT_SSL_VERIFYPEER, false);
    
    $response = curl_exec($ch);
    curl_close($ch);
    
    $tokenData = json_decode($response, true);
    return $tokenData['access_token'] ?? null;
}

// Function to send FCM notifications using v1 API
function sendFCM($tokens, $title, $message, $broadcast_id) {
    $accessToken = getFCMAccessToken();
    if (!$accessToken) {
        error_log('Failed to get FCM access token');
        return false;
    }
    
    $url = 'https://fcm.googleapis.com/v1/projects/' . FIREBASE_PROJECT_ID . '/messages:send';
    
    $responses = [];
    
    foreach ($tokens as $token) {
        $fields = [
            'message' => [
                'token' => $token,
                'notification' => [
                    'title' => $title,
                    'body' => $message
                ],
                'data' => [
                    'broadcast_id' => (string)$broadcast_id,
                    'type' => 'broadcast',

                    // Add route/screen info
                    'screen' => 'BroadcastDetails',
                    'id' => (string)$broadcast_id
                ],
                'android' => [
                    'priority' => 'high'
                ]
            ]
        ];
        
        $headers = [
            'Authorization: Bearer ' . $accessToken,
            'Content-Type: application/json'
        ];
        
        $ch = curl_init();
        curl_setopt($ch, CURLOPT_URL, $url);
        curl_setopt($ch, CURLOPT_POST, true);
        curl_setopt($ch, CURLOPT_HTTPHEADER, $headers);
        curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
        curl_setopt($ch, CURLOPT_SSL_VERIFYPEER, false);
        curl_setopt($ch, CURLOPT_POSTFIELDS, json_encode($fields));
        
        $result = curl_exec($ch);
        if ($result === FALSE) {
            error_log('FCM Send Error: ' . curl_error($ch));
        } else {
            $responses[] = json_decode($result, true);
        }
        curl_close($ch);
    }
    
    return $responses;
}

// Handle file upload
function uploadFile($file, $type) {
    $targetDir = "uploads/broadcast/";
    if (!file_exists($targetDir)) {
        mkdir($targetDir, 0777, true);
    }
    
    $originalName = basename($file["name"]);
    $ext = strtolower(pathinfo($originalName, PATHINFO_EXTENSION));
    $safeName = preg_replace('/[^A-Za-z0-9._-]/', '_', $originalName);
    $fileName = time() . '_' . $safeName;
    $targetFilePath = $targetDir . $fileName;

    // Detect MIME type from the uploaded file (more reliable than trusting the posted type)
    $mime = '';
    if (function_exists('finfo_open')) {
        $finfo = finfo_open(FILEINFO_MIME_TYPE);
        if ($finfo) {
            $mime = finfo_file($finfo, $file['tmp_name']);
            finfo_close($finfo);
        }
    } elseif (!empty($file['type'])) {
        $mime = $file['type'];
    }

    $allowedImageExts = ['jpg', 'jpeg', 'png', 'gif', 'webp'];

    // Determine acceptance based on either declared type or detected MIME/extension
    if (stripos($type, 'image') !== false || stripos($mime, 'image/') === 0) {
        if (!in_array($ext, $allowedImageExts)) {
            return ['success' => false, 'message' => 'Invalid image format'];
        }
    } elseif (stripos($type, 'pdf') !== false || $mime === 'application/pdf' || $ext === 'pdf') {
        if ($ext !== 'pdf') {
            return ['success' => false, 'message' => 'Invalid PDF format'];
        }
    } else {
        // Fallback: allow common image/pdf extensions by extension
        if (!in_array($ext, array_merge($allowedImageExts, ['pdf']))) {
            return ['success' => false, 'message' => 'Unsupported file type'];
        }
    }

    if (!is_uploaded_file($file['tmp_name'])) {
        return ['success' => false, 'message' => 'No uploaded file found'];
    }

    if (move_uploaded_file($file["tmp_name"], $targetFilePath)) {
        return ['success' => true, 'path' => $targetFilePath];
    }

    return ['success' => false, 'message' => 'File upload failed: check folder permissions'];
}

if ($action == 'send_broadcast') {
    $title = mysqli_real_escape_string($db, $_POST['title']);
    $message = mysqli_real_escape_string($db, $_POST['message']);
    $message_type = mysqli_real_escape_string($db, $_POST['message_type']);
    $target_type = mysqli_real_escape_string($db, $_POST['target_type']);
    $is_announcement = intval($_POST['is_announcement']);
    
    $target_batch_id = isset($_POST['target_batch_id']) ? intval($_POST['target_batch_id']) : null;
    $target_class_id = isset($_POST['target_class_id']) ? intval($_POST['target_class_id']) : null;
    $target_group_id = isset($_POST['target_group_id']) ? intval($_POST['target_group_id']) : null;
    $selected_students = isset($_POST['selected_students']) ? $_POST['selected_students'] : '';
    
    $attachment_path = null;
    // echo "Received file: " . (isset($_FILES['attachment']['name']) ? $_FILES['attachment']['name'] : 'No file uploaded') . "\n";
    if (!empty($_FILES['attachment']['name'])) {

        $uploadResult = uploadFile($_FILES['attachment'], $message_type);
        // echo "Upload result: " . print_r($uploadResult, true) . "\n";
        if (!$uploadResult['success']) {
            echo $uploadResult['message'];
            exit;
        }
        // echo "uploadResult: " . print_r($uploadResult, true);
        $returnedPath = isset($uploadResult['path']) ? $uploadResult['path'] : '';
        // Ensure the uploaded file actually exists before saving path
        if ($returnedPath !== '' && file_exists($returnedPath)) {
            // escape for SQL
            $attachment_path = mysqli_real_escape_string($db, $returnedPath);
        } else {
            // echo "Uploaded file not found at: " . $returnedPath;
            $attachment_path = null;
        }
    }
    
    // Insert broadcast message
    $query = "INSERT INTO broadcast_messages 
              (title, message, message_type, attachment_path, sender_id, branch_id, educational_year, 
               target_type, target_batch_id, target_class_id, target_group_id, target_users, is_announcement, status)
              VALUES ('$title', '$message', '$message_type', " . ($attachment_path ? "'$attachment_path'" : "NULL") . ", 
                      '$user_id', '$BranchID', '$year_id', 
                      '$target_type', " . ($target_batch_id ? $target_batch_id : "NULL") . ", 
                      " . ($target_class_id ? $target_class_id : "NULL") . ", 
                      " . ($target_group_id ? $target_group_id : "NULL") . ", 
                      " . ($selected_students ? "'$selected_students'" : "NULL") . ", 
                      $is_announcement, 'sent')";
    
    if (mysqli_query($db, $query)) {
        $broadcast_id = mysqli_insert_id($db);
        $recipients = [];
        
        // --- Target Selection Logic ---
        if ($target_type == 'all') {
            $studentResult = mysqli_query($db, "SELECT inquiry_id as student_id FROM inquiry WHERE branch_id = '$BranchID' AND student_year = '$year_id'");
            while ($row = mysqli_fetch_assoc($studentResult)) { $recipients[] = $row['student_id']; }
        } elseif ($target_type == 'batch' && $target_batch_id) {
            $studentResult = mysqli_query($db, "SELECT i.inquiry_id as student_id FROM inquiry i LEFT JOIN batch_master bm ON bm.class_id=i.class_id WHERE bm.batch_id = $target_batch_id AND i.branch_id = '$BranchID'");
            while ($row = mysqli_fetch_assoc($studentResult)) { $recipients[] = $row['student_id']; }
        } elseif ($target_type == 'class' && $target_class_id) {
            $studentResult = mysqli_query($db, "SELECT inquiry_id as student_id FROM inquiry WHERE class_id = $target_class_id AND branch_id = '$BranchID'");
            while ($row = mysqli_fetch_assoc($studentResult)) { $recipients[] = $row['student_id']; }
        } elseif ($target_type == 'group' && $target_group_id) {
            $studentResult = mysqli_query($db, "SELECT student_id FROM student_group_members WHERE group_id = $target_group_id");
            while ($row = mysqli_fetch_assoc($studentResult)) { $recipients[] = $row['student_id']; }
        } elseif ($target_type == 'selected' && $selected_students) {
            $recipients = explode(',', $selected_students);
        }
        
        // Insert recipients and collect tokens for FCM
        $inserted = 0;
        $fcm_tokens = [];
        foreach ($recipients as $student_id) {
            $student_id = intval(trim($student_id));
            if ($student_id > 0) {
                    // Fetch token for this student
                $tokenQuery = mysqli_query($db, "SELECT fcm_token FROM inquiry WHERE inquiry_id = $student_id AND fcm_token IS NOT NULL");
                if ($tokenRow = mysqli_fetch_assoc($tokenQuery)) {
                    // echo "Student ID $student_id has token: " . $tokenRow['fcm_token'] . "\n";
                    if($tokenRow['fcm_token'] !== '') {
                        // echo "Inserting recipient: Student ID $student_id with token " . $tokenRow['fcm_token'] . "\n";
                        $insertRecipient = "INSERT INTO broadcast_recipients (broadcast_id, student_id) VALUES ($broadcast_id, $student_id)";
                        if (mysqli_query($db, $insertRecipient)) {
                            $fcm_tokens[] = $tokenRow['fcm_token'];
                            $inserted++;
                        }
                    }
                
                }
            }
        }

        if (!empty($fcm_tokens)) {
            sendFCM($fcm_tokens, $title, $message, $broadcast_id);
        }
        
        echo "Broadcast sent successfully to $inserted recipient(s)!";
    } else {
        echo "Error: " . mysqli_error($db);
    }
}

elseif ($action == 'delete_broadcast') {
    $broadcast_id = intval($_POST['broadcast_id']);
    mysqli_query($db, "DELETE FROM broadcast_recipients WHERE broadcast_id = $broadcast_id");
    $result = mysqli_query($db, "SELECT attachment_path FROM broadcast_messages WHERE broadcast_id = $broadcast_id");
    if ($row = mysqli_fetch_assoc($result)) {
        if ($row['attachment_path'] && file_exists($row['attachment_path'])) {
            unlink($row['attachment_path']);
        }
    }
    $query = "DELETE FROM broadcast_messages WHERE broadcast_id = $broadcast_id";
    if (mysqli_query($db, $query)) {
        echo "Broadcast deleted successfully!";
    } else {
        echo "Error: " . mysqli_error($db);
    }
} else {
    echo "Invalid action";
}
?>