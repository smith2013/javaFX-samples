package com.tetra.comm.poi;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

public class AdvancedExcelReader {

    public static void main(String[] args) {
        // Path to the Excel file
    	File file = new File("C:\\Users\\alias-tetra\\test_data.xlsx");
    	if (!file.exists()) {
    	    System.out.println("File not found: " + file.getAbsolutePath());
    	} else {
    	    System.out.println("File found at: " + file.getAbsolutePath());
    	}
        try (FileInputStream fis = new FileInputStream(file);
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
    }

    /**
     * Method to get detailed information about a cell (whether it's part of a merged region and its content).
     */
    private static String getCellInfo(Cell cell, List<CellRangeAddress> mergedRegions) {
        String cellValue = getCellValue(cell);
        boolean isMerged = isCellMerged(cell.getRowIndex(), cell.getColumnIndex(), mergedRegions);

        if (isMerged) {
            return "[Merged] " + cellValue;
        } else {
            return cellValue;
        }
    }

    /**
     * Method to check if a cell is part of a merged region.
     */
    private static boolean isCellMerged(int row, int col, List<CellRangeAddress> mergedRegions) {
        for (CellRangeAddress mergedRegion : mergedRegions) {
            if (mergedRegion.isInRange(row, col)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Helper method to extract the cell value based on its type.
     */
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
