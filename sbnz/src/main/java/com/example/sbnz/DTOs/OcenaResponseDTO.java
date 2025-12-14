package com.example.sbnz.DTOs;

import com.example.sbnz.model.Ocena;

public class OcenaResponseDTO {
    private String klijentId;
    private String objavaId;

    public OcenaResponseDTO(Ocena ocena) {
        klijentId = ocena.getKreator();
        objavaId = ocena.getObjava();
    }

    public String getKlijentId() {
        return klijentId;
    }

    public void setKlijentId(String klijentId) {
        this.klijentId = klijentId;
    }


}
