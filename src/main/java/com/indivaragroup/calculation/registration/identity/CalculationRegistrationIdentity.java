package com.indivaragroup.calculation.registration.identity;

import java.util.HashMap;

public class CalculationRegistrationIdentity {

    public static void main(String[] args) {
        // 1. SAYA PUNYA UANG 10000
        int uang = 1;

        // 2. KALAU SAYA PUNYA UANG 10000 BERARTI SAYA HARUS BUAT KTP
        // 4. BUATKAN KONDISI IF ELSE NYA YG TERJADI POINT 1,2
        if (uang == 10000) {
            System.out.println("Saya punya uang " + uang + ", berarti saya harus buat KTP");

            // 3. KALO SAYA HARUS BUAT KTP BERARTI SAYA HARUS BAYAR UANG SEBESAR 5000
            int biayaKtp = 5000;

            // 5. HASIL TOTAL PENGURANGAN NYA (operator aritmatika -)
            int sisaUang = uang - biayaKtp;

            System.out.println("Biaya pembuatan KTP: " + biayaKtp);
            System.out.println("Hasil total pengurangan: " + sisaUang);
        } else {
            System.out.println("Uang tidak 10000, tidak perlu buat KTP");
        }
    }
}
