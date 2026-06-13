package com.framework.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;

/**
 * ExcelUtils — reads .xlsx test data files using Apache POI.
 *
 * Supports TWO sheet layouts:
 *
 * 1. SIMPLE layout  — row 0 = headers, rows 1+ = data  (readSheet)
 *
 * 2. MULTI-BLOCK layout — the Walnut export format used in this project:
 *    Each test case occupies a block:
 *      Row N   : "Test Case ID"  | TC_XXX
 *      Row N+1 : "Test Case Name"| ...
 *      Row N+2 : (empty)
 *      Row N+3 : "Dataset Name"  | col2 | col3 | ...   ← column headers
 *      Row N+4+: "Test Data -..." | val2 | val3 | ...  ← data rows
 *      (blank row separates next block)
 *
 *  Use readMultiBlockSheet() for the "Test Data" sheet in this project.
 */
public final class ExcelUtils {

    private static final Logger log = LogManager.getLogger(ExcelUtils.class);

    private ExcelUtils() {}

    // ─── Multi-block reader (for Walnut "Test Data" sheet) ────────────────────

    /**
     * Reads the multi-block "Test Data" sheet.
     * Scans for every row whose first cell = "Dataset Name" — that row is treated
     * as the column-header row for the data rows that follow it, until the next
     * blank/separator row.
     *
     * Returns ALL data rows from ALL blocks as a flat list.
     * Each map includes a synthetic key "_datasetName" = the "Dataset Name" cell value.
     */
    public static List<Map<String, String>> readMultiBlockSheet(String filePath, String sheetName) {
        List<Map<String, String>> result = new ArrayList<>();
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                log.error("Sheet '{}' not found in: {}", sheetName, filePath);
                return result;
            }

            int lastRow = sheet.getLastRowNum();
            List<String> currentHeaders = null;

            for (int r = 0; r <= lastRow; r++) {
                Row row = sheet.getRow(r);
                if (row == null) continue;

                String firstCellVal = getCellValue(row.getCell(0)).trim();

                // Detect header row of a block
                if ("Dataset Name".equalsIgnoreCase(firstCellVal)) {
                    currentHeaders = new ArrayList<>();
                    // Read all column headers from this row
                    int lastCol = row.getLastCellNum();
                    for (int c = 0; c < lastCol; c++) {
                        String h = getCellValue(row.getCell(c)).trim();
                        currentHeaders.add(h.isEmpty() ? "_col" + c : h);
                    }
                    continue;
                }

                // Skip metadata rows (Test Case ID, Test Case Name, empty)
                if (firstCellVal.isEmpty()
                        || "Test Case ID".equalsIgnoreCase(firstCellVal)
                        || "Test Case Name".equalsIgnoreCase(firstCellVal)) {
                    continue;
                }

                // Data row — only if we have headers
                if (currentHeaders != null && firstCellVal.startsWith("Test Data")) {
                    Map<String, String> rowMap = new LinkedHashMap<>();
                    for (int c = 0; c < currentHeaders.size(); c++) {
                        Cell cell = row.getCell(c);
                        rowMap.put(currentHeaders.get(c), cell != null ? getCellValue(cell).trim() : "");
                    }
                    result.add(rowMap);
                }
            }

            log.info("readMultiBlockSheet: read {} data rows from '{}' sheet in {}",
                    result.size(), sheetName, filePath);

        } catch (IOException e) {
            log.error("Failed to read multi-block sheet '{}': {}", sheetName, e.getMessage());
        }
        return result;
    }

    /**
     * From the multi-block sheet, returns the FIRST data row where
     * the "Dataset Name" column equals the given value (case-insensitive).
     */
    public static Map<String, String> getTestDataByDatasetName(
            String filePath, String sheetName, String datasetName) {
        List<Map<String, String>> allRows = readMultiBlockSheet(filePath, sheetName);
        for (Map<String, String> row : allRows) {
            if (datasetName.equalsIgnoreCase(row.getOrDefault("Dataset Name", ""))) {
                return row;
            }
        }
        log.warn("No test data found for Dataset Name '{}' in sheet '{}'", datasetName, sheetName);
        return Collections.emptyMap();
    }

    // ─── Simple sheet reader (row 0 = headers) ────────────────────────────────

    /**
     * Reads a flat sheet: row 0 = headers, rows 1+ = data.
     * Skips rows where column 0 is empty.
     */
    public static List<Map<String, String>> readSheet(String filePath, String sheetName) {
        List<Map<String, String>> data = new ArrayList<>();
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                log.error("Sheet '{}' not found in: {}", sheetName, filePath);
                return data;
            }

            Row headerRow = sheet.getRow(0);
            if (headerRow == null) return data;

            List<String> headers = new ArrayList<>();
            for (Cell cell : headerRow) {
                headers.add(getCellValue(cell).trim());
            }

            for (int r = 1; r <= sheet.getLastRowNum(); r++) {
                Row row = sheet.getRow(r);
                if (row == null) continue;
                String firstCell = getCellValue(row.getCell(0));
                if (firstCell == null || firstCell.trim().isEmpty()) continue;

                Map<String, String> rowMap = new LinkedHashMap<>();
                for (int c = 0; c < headers.size(); c++) {
                    Cell cell = row.getCell(c);
                    rowMap.put(headers.get(c), cell != null ? getCellValue(cell).trim() : "");
                }
                data.add(rowMap);
            }
            log.info("readSheet: read {} rows from '{}' in {}", data.size(), sheetName, filePath);
        } catch (IOException e) {
            log.error("Failed to read sheet '{}': {}", sheetName, e.getMessage());
        }
        return data;
    }

    /**
     * Read a specific cell value (0-based row/col indices).
     */
    public static String readCell(String filePath, String sheetName, int rowIndex, int colIndex) {
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) return "";
            Row row = sheet.getRow(rowIndex);
            if (row == null) return "";
            Cell cell = row.getCell(colIndex);
            return cell != null ? getCellValue(cell).trim() : "";
        } catch (IOException e) {
            log.error("Failed to read cell [{},{}]: {}", rowIndex, colIndex, e.getMessage());
            return "";
        }
    }

    /**
     * Flat-sheet helper: returns rows matching a column value.
     */
    public static List<Map<String, String>> getRowsByColumnValue(
            String filePath, String sheetName, String columnName, String value) {
        List<Map<String, String>> matching = new ArrayList<>();
        for (Map<String, String> row : readSheet(filePath, sheetName)) {
            if (value.equalsIgnoreCase(row.getOrDefault(columnName, ""))) {
                matching.add(row);
            }
        }
        return matching;
    }

    /**
     * Flat-sheet helper: returns first matching row or empty map.
     */
    public static Map<String, String> getFirstRowByColumnValue(
            String filePath, String sheetName, String columnName, String value) {
        List<Map<String, String>> rows = getRowsByColumnValue(filePath, sheetName, columnName, value);
        return rows.isEmpty() ? Collections.emptyMap() : rows.get(0);
    }

    /**
     * TestNG @DataProvider helper for flat sheets.
     */
    public static Object[][] getDataProviderData(String filePath, String sheetName) {
        List<Map<String, String>> rows = readSheet(filePath, sheetName);
        Object[][] data = new Object[rows.size()][1];
        for (int i = 0; i < rows.size(); i++) data[i][0] = rows.get(i);
        return data;
    }

    // ─── Internal ─────────────────────────────────────────────────────────────

    private static String getCellValue(Cell cell) {
        if (cell == null) return "";
        return new DataFormatter().formatCellValue(cell);
    }
}
