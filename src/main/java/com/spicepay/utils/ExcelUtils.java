package com.spicepay.utils;

import org.apache.poi.ss.usermodel.*;
import java.io.InputStream;
import java.io.IOException;

public class ExcelUtils {

	private static int currentRowIndex = 1; // Start from 1 to skip the header row

	public static Object[][] getTestData(String excelFileName, String sheetName) throws IOException {
		try (InputStream fis = ExcelUtils.class.getClassLoader().getResourceAsStream(excelFileName)) {
			if (fis == null) {
				throw new IOException("Excel file not found in resources folder: " + excelFileName);
			}

			Workbook workbook = WorkbookFactory.create(fis);
			Sheet sheet = workbook.getSheet(sheetName);
			if (sheet == null) {
				throw new IOException("Sheet '" + sheetName + "' not found in the Excel file.");
			}

			int rowCount = sheet.getPhysicalNumberOfRows();
			int columnCount = sheet.getRow(0).getPhysicalNumberOfCells();
			Object[][] data = new Object[rowCount - 1][columnCount];

			int rowIndex = 0;
			for (Row row : sheet) {
				if (row.getRowNum() == 0)
					continue; // Skip header row
				for (int colIndex = 0; colIndex < columnCount; colIndex++) {
					Cell cell = row.getCell(colIndex);
					if (cell != null) {
						data[rowIndex][colIndex] = getCellValue(cell);
					} else {
						data[rowIndex][colIndex] = ""; // Handle empty cells as empty strings
					}
				}
				rowIndex++;
			}

			return data;
		}
	}

	private static String getCellValue(Cell cell) {
		switch (cell.getCellType()) {
		case NUMERIC:
			return String.valueOf(cell.getNumericCellValue());
		case STRING:
			return cell.getStringCellValue();
		case BOOLEAN:
			return String.valueOf(cell.getBooleanCellValue());
		case FORMULA:
			if (cell.getCachedFormulaResultType() == CellType.NUMERIC) {
				return String.valueOf(cell.getNumericCellValue());
			} else if (cell.getCachedFormulaResultType() == CellType.STRING) {
				return cell.getStringCellValue();
			} else {
				return "";
			}
		case BLANK:
			return "";
		default:
			return "";
		}
	}

	public static String[] getNextRowData(String excelFileName, String sheetName) throws IOException {
		try (InputStream fis = ExcelUtils.class.getClassLoader().getResourceAsStream(excelFileName)) {
			if (fis == null) {
				throw new IOException("Excel file not found in resources folder: " + excelFileName);
			}

			Workbook workbook = WorkbookFactory.create(fis);
			Sheet sheet = workbook.getSheet(sheetName);
			if (sheet == null) {
				throw new IOException("Sheet '" + sheetName + "' not found in the Excel file.");
			}

			// Get next row of data if exists
			if (currentRowIndex < sheet.getPhysicalNumberOfRows()) {
				Row row = sheet.getRow(currentRowIndex);
				String amount = getCellValue(row.getCell(0)); // Assuming amount is in the first column
				String upiId = getCellValue(row.getCell(1)); // Assuming UPI ID is in the second column
				currentRowIndex++; // Move to the next row for the next call

				return new String[] { amount, upiId };
			} else {
				return new String[] { "", "" }; // If no more rows, return empty strings
			}
		}
	}

	public static void resetRowIndex() {
		currentRowIndex = 1; // Reset to 1 to start from the second row
	}
}
