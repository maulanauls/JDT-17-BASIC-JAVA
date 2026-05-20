package com.indivaragroup.house.floor.logic;

import com.indivaragroup.house.floor.dto.CeramicDTO;

public class CheckCeramic {

    public void checkingCeramicName() {
        CeramicDTO ceramic = new CeramicDTO();

        // 1. TOLONG ISI NAMA KERAMIK = MARMER
        // 2. BUAT KAN KONDISI APABILA DARI CLASS CERAMIC NAME CERAMIC VARIABLE NYA
        // ADALAH MARMER

        ceramic.setNameCeramic("MARMER");

        if(ceramic.getNameCeramic().equals("MARMER")) {
            System.out.println("INI BETUL MARMER --- " + true);
        } else {
            System.out.println("INI BUKAN MARMER --- " + false);
        }

        ceramic.setNameCeramic("MARMER");

        if(ceramic.getNameCeramic() != "Marmer") {
            System.out.println("INI BETUL MARMER --- " + true);
        } else {
            System.out.println("INI BUKAN MARMER --- " + false);
        }
    }
}
