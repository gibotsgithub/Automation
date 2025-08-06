//package StepDefinition;
//
//import org.apache.poi.ss.usermodel.*;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//
//import java.io.FileInputStream;
//import java.io.IOException;
//
//public class ExcelUtils {
//    private static Workbook workbook;
//    private static Sheet sheet;
//
//    // Load the Excel file
//    public static void loadExcel(String filePath, String sheetName) throws IOException {
//        FileInputStream file = new FileInputStream(filePath);
//        workbook = new XSSFWorkbook(file);
//        sheet = workbook.getSheet(sheetName);
//    }
//
//    // Get data from a specific cell
//    public static String getCellData(int row, int col) {
//        Cell cell = sheet.getRow(row).getCell(col);
//        return cell.toString();
//    }
//
//    // Close the Excel file
//    public static void closeExcel() throws IOException {
//        workbook.close();
//    }
//}











package StepDefinition;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.List;
//
public class ExcelUtils {
    private static Workbook workbook;
    private static Sheet sheet;

    // Load the Excel file
    public static void loadExcel(String filePath, String sheetName) throws IOException {
        FileInputStream file = new FileInputStream(filePath);
        workbook = new XSSFWorkbook(file);
        sheet = workbook.getSheet(sheetName);
    }

    // Get data from a specific cell
    public static String getCellData(int row, int col) {
        Cell cell = sheet.getRow(row).getCell(col);

        if (cell == null) {
            return ""; // Handle empty cells
        }

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue(); // Return as String
                
            case NUMERIC:
                // Check if it's a whole number (like phone number or ID)
                if (cell.getNumericCellValue() % 1 == 0) {
                    return String.valueOf((long) cell.getNumericCellValue()); // Convert to long
                } else {
                    // If it's a decimal number, format properly
                    DecimalFormat df = new DecimalFormat("0.########");
                    return df.format(cell.getNumericCellValue());
                }

            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());

            case FORMULA:
                return cell.getCellFormula(); // Return formula as string

            default:
                return "";
        }
    }

    // Close the Excel file
    public static void closeExcel() throws IOException {
        workbook.close();
    }

	public static List<String[]> getAllUsers() {
		// TODO Auto-generated method stub
		return null;
	}
}
//multiple users



//package StepDefinition;
//
//import org.apache.poi.ss.usermodel.*;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.text.DecimalFormat;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Map;
//import java.util.HashMap;
//
//public class ExcelUtils {
//    private static Workbook workbook;
//    private static Sheet sheet;
//
//    // Load Excel file and sheet dynamically
//    public static void loadExcel(String filePath, String sheetName) throws IOException {
//        FileInputStream file = new FileInputStream(filePath);
//        workbook = new XSSFWorkbook(file);
//        sheet = workbook.getSheet(sheetName);
//    }
//
//    public static String getCellData(int row, int col) {
//        Cell cell = sheet.getRow(row).getCell(col);
//        if (cell == null) return ""; // Handle empty cells
//
//        switch (cell.getCellType()) {
//            case STRING:
//                return cell.getStringCellValue();
//
//            case NUMERIC:
//                if (DateUtil.isCellDateFormatted(cell)) {
//                    return cell.getDateCellValue().toString(); // Convert date to string
//                } else if (cell.getNumericCellValue() % 1 == 0) {
//                    return String.valueOf((long) cell.getNumericCellValue()); // Convert whole numbers
//                } else {
//                    return String.valueOf(cell.getNumericCellValue()); // Keep decimal numbers
//                }
//
//            case BOOLEAN:
//                return String.valueOf(cell.getBooleanCellValue());
//
//            case FORMULA:
//                try {
//                    return String.valueOf(cell.getNumericCellValue());
//                } catch (IllegalStateException e) {
//                    return cell.getStringCellValue();
//                }
//
//            default:
//                return "";
//        }
//    }
//
//    // Get all data as a list of maps (Column Name -> Value)
//    public static List<Map<String, String>> getAllData() {
//        List<Map<String, String>> dataList = new ArrayList<>();
//        int rowCount = sheet.getPhysicalNumberOfRows();
//        Row headerRow = sheet.getRow(0); // Get column headers
//
//        for (int i = 1; i < rowCount; i++) { // Skip header row
//            Row row = sheet.getRow(i);
//            if (row == null) continue;
//
//            Map<String, String> dataMap = new HashMap<>();
//            for (int j = 0; j < headerRow.getPhysicalNumberOfCells(); j++) {
//                String header = getCellData(0, j); // Column name
//                String value = getCellData(i, j);  // Row value
//                dataMap.put(header, value);
//            }
//            dataList.add(dataMap);
//        }
//        return dataList;
//    }
//
//    // Close Excel file
//    public static void closeExcel() throws IOException {
//        workbook.close();
//    }
//
//	public static List<String[]> getAllUsers() {
//		// TODO Auto-generated method stub
//		return null;
//	}
//}
