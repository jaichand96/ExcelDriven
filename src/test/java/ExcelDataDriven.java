import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDataDriven {

	public ArrayList<String> getData(String testCaseName) throws IOException {
		// TODO Auto-generated method stub
		ArrayList<String> a = new ArrayList<String>();
		
		// FileInputStream argument
		FileInputStream fis = new FileInputStream("D://AutoSelTest.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(fis);

		int sheets = workbook.getNumberOfSheets();
		for (int i = 0; i < sheets; i++) {

			if (workbook.getSheetName(i).equalsIgnoreCase("Sheet1")) {
				XSSFSheet sheet = workbook.getSheetAt(i);

				// Identify testcases column by scanning entire row

				Iterator<Row> rows = sheet.iterator(); // sheet is collection of rows
				Row firstRow = rows.next();
				Iterator<Cell> cells = firstRow.cellIterator(); // row is collection of cells
				int k = 0;
				int column = 0;

				while (cells.hasNext()) {

					Cell value = cells.next();
					if (value.getStringCellValue().equalsIgnoreCase("Sheet1")) {

						column = k;

					}
					k++;

				}
				System.out.println(column);
				
				//once column is identified then scan the entire column to identify your required data
				while(rows.hasNext()) {
					
					Row r = rows.next();
					
					if(r.getCell(column).getStringCellValue().equalsIgnoreCase(testCaseName)) {
						
						//pull the cells data from the required column
						Iterator<Cell> c = r.cellIterator();
						while(c.hasNext()) {
							Cell cv = c.next();
							if(cv.getCellType()==CellType.STRING) {
								a.add(cv.getStringCellValue());
							} else {
								a.add(NumberToTextConverter.toText(cv.getNumericCellValue()));
							}
							
						}
					}
					
				}

			}
		}
		return a;

	}

	private double getStringCellValue() {
		// TODO Auto-generated method stub
		return 0;
	}

}
