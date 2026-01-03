//Készítette: Cipola Ákos
//Osztály : II-N
//Dátum : 2026.01.04
package com.example.controllers;

import java.util.ArrayList;

import com.example.models.Plant;
import com.example.models.Restapi;
import com.example.views.ShowPlants;

public class MainController {

    public static void startProgram() {

        ArrayList<Plant> plantList = new Restapi().getPlants();

        if (plantList == null) {
            System.out.println("Nem érkezett adat a szervertől!");
            return;
        }

        ShowPlants.startShow(plantList);
    }
}
