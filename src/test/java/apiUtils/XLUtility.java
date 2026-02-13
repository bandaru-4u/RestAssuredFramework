package apiUtils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class XLUtility {

    private FileInputStream fis;
    private Workbook workbook;
    
    public XLUtility(String excelPath) throws IOException {
       fis = new FileInputStream(excelPath);
        workbook = new XSSFWorkbook(fis);
    }

    public Object[][] getSheetData(String sheetName) throws IOException {
        Sheet sheet = workbook.getSheet(sheetName);
        int rowCount = sheet.getPhysicalNumberOfRows();
        int colCount = sheet.getRow(0).getLastCellNum();

        Object[][] data = new Object[rowCount - 1][colCount];

        for (int i = 1; i < rowCount; i++) {
            Row row = sheet.getRow(i);
            for (int j = 0; j < colCount; j++) {
                Cell cell = row.getCell(j);
                data[i - 1][j] = getCellValue(cell);
            }
        }
               
        return data;
    }
    
    public int getColNo(String colName)
    {
    	int colNo=0;
    	Sheet sheet = workbook.getSheet("Users");
    	Row row =  sheet.getRow(0);
    	for(int i = 0; i< row.getPhysicalNumberOfCells();i++)
    	{
    		if(row.getCell(i).getStringCellValue().equals(colName))
    				{ colNo++;
    				break;
    				}
    	}
		return colNo;
    }

    private Object getCellValue(Cell cell) {
        if (cell == null) return "";
        switch (cell.getCellType()) {
            case STRING: return cell.getStringCellValue();
            case NUMERIC: return cell.getNumericCellValue();
            case BOOLEAN: return cell.getBooleanCellValue();
            default: return "";
        }
    }
}
