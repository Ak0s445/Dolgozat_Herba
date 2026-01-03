//Készítette: Cipola Ákos
//Osztály : II-N
//Dátum : 2026.01.04
package com.example.views;

import java.util.ArrayList;

import com.example.models.Plant;

public class ShowPlants {

    public static void startShow(ArrayList<Plant> plantList) {

        System.out.printf("%3s %-20s\n", "ID", "NÉV");
        System.out.println("---------------------------");

        for (Plant plant : plantList) {
            System.out.printf(
                "%3d %-20s\n",
                plant.getId(),
                plant.getName()
            );
        }
    }
}
