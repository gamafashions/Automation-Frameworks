package datadriven;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DataDrivenXcel {

	public Object[][] datadriven() {
		try {
			DataFormatter format = new DataFormatter();

			File file = new File("C:\\Users\\Lenovo\\eclipse-workspace\\Ganesh\\Cucumber_TestNg_Junit_Ganesh\\Excel\\Book1.xlsx");
			FileInputStream stream = new FileInputStream(file);

			XSSFWorkbook book = new XSSFWorkbook(stream);
			XSSFSheet sheet = book.getSheet("Sheet1");

			int rowcount = sheet.getPhysicalNumberOfRows();
			XSSFRow row = sheet.getRow(0);
			int cellcount = row.getLastCellNum();

			Object data[][] = new Object[rowcount - 1][cellcount];

			for (int i = 0; i < rowcount - 1; i++) {
				row = sheet.getRow(i + 1);
//				if (row.getCell(0).toString().contains("")) {
					for (int j = 0; j < cellcount; j++) {
						data[i][j] = format.formatCellValue(row.getCell(j));
					}
//				}
			}
			book.close();
			return data;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
