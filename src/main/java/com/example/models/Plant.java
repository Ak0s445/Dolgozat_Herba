//Készítette: Cipola Ákos
//Osztály : II-N
//Dátum : 2026.01.04
package com.example.models;

public class Plant {

    int id;
    String name;

    public Plant() {
    }

    public Plant(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
