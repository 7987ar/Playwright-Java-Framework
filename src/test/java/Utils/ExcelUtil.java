package Utils;

import org.apache.poi.xssf.usermodel.*;
import java.io.FileInputStream;

public class ExcelUtil {

    public static String getData(int row, int col) {

        try {
            FileInputStream fis = new FileInputStream("src/test/resources/testdata.xlsx");
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            XSSFSheet sheet = workbook.getSheet("Sheet1");

            return sheet.getRow(row).getCell(col).getStringCellValue();

        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}