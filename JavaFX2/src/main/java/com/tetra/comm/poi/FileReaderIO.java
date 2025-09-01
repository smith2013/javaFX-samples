package com.tetra.comm.poi;

import java.io.FileInputStream;
import java.io.IOException;

public class FileReaderIO {
    public static void main(String[] args) {
        String filePath = "C:\\Users\\alias-tetra\\test_data.xlsx";
        
        // Capture start time
        long startTime = System.nanoTime();
        
        try (FileInputStream fis = new FileInputStream(filePath)) {
            int byteData;
            while ((byteData = fis.read()) != -1) {
                // Simulate file processing (in a real scenario, you'd process this data)
            	  System.out.print((char) byteData);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Capture end time
        long endTime = System.nanoTime();
        
        // Calculate and print the elapsed time in milliseconds
        long duration = (endTime - startTime) / 1_000_000; // Convert to milliseconds
        System.out.println("Time taken using java.io: " + duration + " ms");
    }
}
