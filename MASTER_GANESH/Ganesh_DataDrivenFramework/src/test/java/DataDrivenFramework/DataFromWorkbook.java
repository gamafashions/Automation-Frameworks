package DataDrivenFramework;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class DataFromWorkbook {

	private String[][] getDataFromWorkBook() throws IOException {
		DataFormatter format = new DataFormatter();
		File file = new File(
				"C:\\Users\\Lenovo\\eclipse-workspace\\Ganesh\\DataDrivenFramework_Ganesh\\src\\test\\resources\\TestData\\Tricentis_TestData.xlsx");
		FileInputStream stream = new FileInputStream(file);
		XSSFWorkbook book = new XSSFWorkbook(stream);
		XSSFSheet sheet = book.getSheet("Tosca");
//		int physicalNumberOfRows = sheet.getPhysicalNumberOfRows();
//		System.out.println("physicalNumberOfRows --> " + physicalNumberOfRows);
		int lastRowNum = sheet.getLastRowNum();
		System.out.println("lastRowNum --> " + lastRowNum);
		XSSFRow row = sheet.getRow(0);
//		int physicalNumberOfCells = row.getPhysicalNumberOfCells();
//		System.out.println("physicalNumberOfCells --> " + physicalNumberOfCells);
		int lastCellNum = row.getLastCellNum();
		System.out.println("lastCellNum --> " + lastCellNum);
//		String data = null;
		String[][] result = new String[lastRowNum][lastCellNum];
		System.out.println("size of array " + result.length);
		for (int i = 1; i < lastRowNum + 1; i++) {
			row = sheet.getRow(i);
			if (row != null) {
				for (int j = 0; j < lastCellNum; j++) {
					XSSFCell cell = row.getCell(j);
					if (cell != null) {
//				String stringCellValue = cell.getStringCellValue();
						String data = format.formatCellValue(cell);
						result[i - 1][j] = data;
						System.out.println("result --> " + (i - 1) + ":" + j + " " + data);
					}
				}
			}
		}
		book.close();
		stream.close();
		return result;
	}
	@Test
	private void getExcellDataToMap() throws IOException {
		DataFormatter format = new DataFormatter();
	    File file = new File(
	            "D:\\Eclipse_GaneshWorkspace\\DataDrivenFramework_Ganesh\\src\\test\\resources\\TestData\\Tricentis_TestData.xlsx");
	    
	    try (FileInputStream stream = new FileInputStream(file);
	         XSSFWorkbook book = new XSSFWorkbook(stream)) {
	        
	        XSSFSheet sheet = book.getSheet("tosca1");
	        int lastRowNum = sheet.getLastRowNum();
	        System.out.println("lastRowNum --> " + lastRowNum);
	        
	        XSSFRow headerRow = sheet.getRow(0);
	        if (headerRow == null) {
	            System.out.println("Header row is missing.");
	            return;
	        }
	        
	        int lastCellNum = headerRow.getLastCellNum();
	        System.out.println("lastCellNum --> " + lastCellNum);

	        // Array size: lastRowNum + 1 to include header row, lastCellNum columns
	
	        List<Map<String, String>> list = new LinkedList<>();
	      

	        // Process header row
	        Map<String, Integer> headerMap = new LinkedHashMap<>();
	        for (int j = 0; j < lastCellNum; j++) {
	            String header = format.formatCellValue(headerRow.getCell(j));
	            headerMap.put(header, j);
	        }

	        // Process data rows
	        for (int i = 1; i <= lastRowNum; i++) {
	            XSSFRow row = sheet.getRow(i);
	            if (row != null) {
	                Map<String, String> map = new LinkedHashMap<>();
	                for (int j = 0; j < lastCellNum; j++) {
	                    XSSFCell cell = row.getCell(j);
	                    if (cell != null) {
	                        String data = format.formatCellValue(cell);
	                        String header = headerRow.getCell(j) != null ? headerRow.getCell(j).toString() : "Column" + j;
	                        map.put(header, data); // Save data in map
	                    }
	                }
	                list.add(map); // Add map to the list
	            }
	        }

	        System.out.println(list);
	    }
	

}

	public static void main(String[] args) throws IOException {
		DataFromWorkbook d = new DataFromWorkbook();
		d.getDataFromWorkBook();
	}
}
