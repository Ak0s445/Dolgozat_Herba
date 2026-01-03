//Készítette: Cipola Ákos
//Osztály : II-N
//Dátum : 2026.01.04
package com.example.models;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

import com.google.gson.Gson;

public class Restapi {

    
    private final String url = "http://localhost:8000/api/herbs";

    public ArrayList<Plant> getPlants() {
        try {
            URL obj = new URL(url);
            HttpURLConnection con = (HttpURLConnection) obj.openConnection();
            con.setRequestMethod("GET");

            int responseCode = con.getResponseCode();
            if (responseCode != 200) {
                System.out.println("Hiba a szerverrel: " + responseCode);
                return null;
            }

            BufferedReader in = new BufferedReader(
                new InputStreamReader(con.getInputStream())
            );

            String inputLine;
            StringBuilder response = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }

            in.close();
            con.disconnect();

            
            Gson gson = new Gson();
            Result result = gson.fromJson(response.toString(), Result.class);

            if (result.success) {
                return result.data;
            }

            return null;

        } catch (Exception e) {
            System.out.println("Hiba a REST API lekérés során: " + e.getMessage());
            return null;
        }
    }
}
