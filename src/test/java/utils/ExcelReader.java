package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Map;

public class ExcelReader {

    // WHY: reads TestManager.xlsx, returns map TCNumber -> Execution flag
    // HOW used: ExcelReader.getExecutionMap().get("TC01") gives "Yes"
    public static Map<String, String> getExecutionMap() {
        Map<String, String> map = new HashMap<>();
        try {
            // Open Excel file
            FileInputStream fis = new FileInputStream("src/test/resources/TestManager.xlsx");
            Workbook workbook = new XSSFWorkbook(fis); // XSSF = .xlsx format
            Sheet sheet = workbook.getSheetAt(0);      // first sheet

            // Row 0 is header, so start from row 1
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                String tc = row.getCell(0).getStringCellValue();        // TCNumber column
                String execution = row.getCell(2).getStringCellValue(); // Execution column
                map.put(tc, execution);
            }
            workbook.close();
        } catch (Exception e) {
            System.out.println("Excel read error: " + e.getMessage());
        }
        return map;
    }

    // WHY: same idea for Reports column
    public static Map<String, String> getReportsMap() {
        Map<String, String> map = new HashMap<>();
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/TestManager.xlsx");
            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheetAt(0);
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                map.put(row.getCell(0).getStringCellValue(),
                        row.getCell(3).getStringCellValue()); // Reports column
            }
            workbook.close();
        } catch (Exception e) {
            System.out.println("Excel read error: " + e.getMessage());
        }
        return map;
    }
}