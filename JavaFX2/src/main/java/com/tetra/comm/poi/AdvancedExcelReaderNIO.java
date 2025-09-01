package com.tetra.comm.poi;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class AdvancedExcelReaderNIO {

    public static void main(String[] args) {
        // Path to the Excel file
        String excelFilePath = "C:\\Users\\alias-tetra\\test_data.xlsx";
        Path path = Paths.get(excelFilePath);

        // Measure start time
        long startTime = System.nanoTime();

        // Use FileChannel with FileInputStream for reading the Excel file
        try (FileChannel fileChannel = FileChannel.open(path);
             FileInputStream fis = new FileInputStream(path.toFile());
             Workbook workbook = new XSSFWorkbook(fis)) {

            // Read the first sheet
            Sheet sheet = workbook.getSheetAt(0);

            // Get the merged regions
            List<CellRangeAddress> mergedRegions = sheet.getMergedRegions();

            System.out.println("Merged Regions: ");
            for (CellRangeAddress region : mergedRegions) {
                System.out.printf("Merged from Row %d, Column %d to Row %d, Column %d\n",
                        region.getFirstRow(), region.getFirstColumn(),
                        region.getLastRow(), region.getLastColumn());
            }

            System.out.println("\nSheet Data:\n");

            // Iterate through rows and columns
            boolean isHeader = true; // Assume first row is the header

            for (Row row : sheet) {
                // Determine if the current row is a header (for simplicity, consider the first row as header)
                if (isHeader) {
                    System.out.println("[Header]");
                    isHeader = false;  // Set header flag to false after processing first row
                } else {
                    System.out.println("[Data]");
                }

                for (Cell cell : row) {
                    String cellInfo = getCellInfo(cell, mergedRegions);
                    System.out.print(cellInfo + "\t");
                }
                System.out.println();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        // Measure end time
        long endTime = System.nanoTime();
        // Calculate and print the elapsed time in milliseconds
        long duration = (endTime - startTime) / 1_000_000; // Convert to milliseconds
        System.out.println("Time taken using java.nio: " + duration + " ms");
    }

    // Method to get cell information with merged region detection
    private static String getCellInfo(Cell cell, List<CellRangeAddress> mergedRegions) {
        String cellValue = getCellValue(cell);
        boolean isMerged = isCellMerged(cell.getRowIndex(), cell.getColumnIndex(), mergedRegions);
        if (isMerged) {
            return "[Merged] " + cellValue;
        } else {
            return cellValue;
        }
    }

    // Method to check if the cell is part of a merged region
    private static boolean isCellMerged(int row, int col, List<CellRangeAddress> mergedRegions) {
        for (CellRangeAddress mergedRegion : mergedRegions) {
            if (mergedRegion.isInRange(row, col)) {
                return true;
            }
        }
        return false;
    }

    // Helper method to get the cell value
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
