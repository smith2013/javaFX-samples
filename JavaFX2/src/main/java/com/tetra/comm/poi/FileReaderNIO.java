package com.tetra.comm.poi;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class FileReaderNIO {
    public static void main(String[] args) {
        String filePath = "C:\\Users\\alias-tetra\\test_data.xlsx";
        Path path = Paths.get(filePath);
        
        // Capture start time
        long startTime = System.nanoTime();
        
        // Use FileChannel and ByteBuffer
        try (FileChannel fileChannel = FileChannel.open(path, StandardOpenOption.READ)) {
            ByteBuffer buffer = ByteBuffer.allocate(1024); // Allocate a buffer to read file content
            int bytesRead = fileChannel.read(buffer); // Read data into the buffer

            while (bytesRead != -1) {
                buffer.flip(); // Flip the buffer for reading
                while (buffer.hasRemaining()) {
                    // Simulate file processing (in a real scenario, you'd process this data)
                	 System.out.print((char) buffer.get());
                }
                buffer.clear(); // Clear the buffer for the next read
                bytesRead = fileChannel.read(buffer);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Capture end time
        long endTime = System.nanoTime();
        
        // Calculate and print the elapsed time in milliseconds
        long duration = (endTime - startTime) / 1_000_000; // Convert to milliseconds
        System.out.println("Time taken using java.nio: " + duration + " ms");
    }
}
