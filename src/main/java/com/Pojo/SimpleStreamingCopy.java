package com.Pojo;

import java.io.*;

public class SimpleStreamingCopy {

    public void copy(String inputPath, String outputPath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(inputPath));
             BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {

            String line;
            while ((line = reader.readLine()) != null) {

                // Write line
                writer.write(line);
                writer.newLine();
                writer.flush();

                // 5 second delay
                try {
                    Thread.sleep(5000); // 5000 ms = 5 sec
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}
