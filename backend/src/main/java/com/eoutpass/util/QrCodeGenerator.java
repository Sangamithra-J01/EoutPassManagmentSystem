package com.eoutpass.util;

import java.util.Base64;
import java.util.UUID;

public class QrCodeGenerator {
    
    public static String generateQRCodeData(Long outpassId, String studentEmail) {
        String data = UUID.randomUUID().toString();
        return Base64.getEncoder().encodeToString(
                (outpassId + ":" + studentEmail + ":" + data).getBytes()
        );
    }

    public static boolean validateQRCode(String qrCode, Long outpassId, String studentEmail) {
        try {
            String decodedData = new String(Base64.getDecoder().decode(qrCode));
            String[] parts = decodedData.split(":");
            return parts.length >= 2 && 
                   parts[0].equals(outpassId.toString()) && 
                   parts[1].equals(studentEmail);
        } catch (Exception e) {
            return false;
        }
    }
}
