package com.tetra.comm.poi;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class ExcelReaderMappedByteBuffer {
    public static void main(String[] args) {
        String excelFilePath = "C:\\Users\\alias-tetra\\test_data.xlsx";
        Path path = Paths.get(excelFilePath);

        // Measure start time
        long startTime = System.nanoTime();

        // Use FileChannel and MappedByteBuffer
        try (FileChannel fileChannel = FileChannel.open(path, StandardOpenOption.READ)) {
            // Map the entire file into memory
            ByteBuffer buffer = fileChannel.map(FileChannel.MapMode.READ_ONLY, 0, fileChannel.size());

            // Convert the ByteBuffer into a byte array to wrap in InputStream
            byte[] byteArray = new byte[buffer.remaining()];
            buffer.get(byteArray);

            // Use ByteArrayInputStream for Apache POI XSSFWorkbook
            try (ByteArrayInputStream bais = new ByteArrayInputStream(byteArray);
                 Workbook workbook = new XSSFWorkbook(bais)) {

                // Read the first sheet
                Sheet sheet = workbook.getSheetAt(0);

                // Iterate through the rows and cells
                for (Row row : sheet) {
                    for (Cell cell : row) {
                        System.out.print(getCellValue(cell) + "\t");
                    }
                    System.out.println();
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        // Measure end time
        long endTime = System.nanoTime();
        // Calculate and print the elapsed time in milliseconds
        long duration = (endTime - startTime) / 1_000_000; // Convert to milliseconds
        System.out.println("Time taken using java.nio with MappedByteBuffer: " + duration + " ms");
    }

    // Helper method to extract the cell value based on its type
    private static String getCellValue(Cell cell) {
        if (cell == null) {
            return "";
        }

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    return String.valueOf(cell.getNumericCellValue());
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            case BLANK:
                return "";
            default:
                return "Unknown Value";
        }
    }
}
