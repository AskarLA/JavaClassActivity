package com.example;

import com.google.gson.Gson;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        try {
            Gson gson = new Gson();
            String jsonInput = Files.readString(Paths.get("Input.txt"));
            User userFromJson = gson.fromJson(jsonInput, User.class);
            System.out.println("Deserialized user: " + userFromJson.getName());

            Address address = new Address("456 Park Ave", "New York", "USA");
            User newUser = new User(2, "Jane Smith", "janesmith@example.com", 28, address);
            String jsonOutput = gson.toJson(newUser);
            Files.writeString(Paths.get("Output.txt"), jsonOutput);
            System.out.println("JSON has been written to Output.txt");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}