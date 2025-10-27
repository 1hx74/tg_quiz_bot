package org.example;

import java.io.*;

public class Token {
    String token = "";

    public String get() {
        this.load();
        return token;
    }

    private void load() {
        String fileName = "/TOKEN_BOT.txt";

        try (InputStream is = getClass().getResourceAsStream(fileName)) {
            assert is != null;
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
                token = reader.readLine();
                System.out.println("token loaded");
            }
        } catch (IOException e) {
            System.err.println("[ERROR]: " + e.getMessage());
        }
    }
}
