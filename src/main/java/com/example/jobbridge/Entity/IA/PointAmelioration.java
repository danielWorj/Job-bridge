package com.example.jobbridge.Entity.IA;

import lombok.Data;

@Data
public class PointAmelioration {
    String intitule ;

    public PointAmelioration(String intitule) {
        this.intitule = intitule;
    }
}
