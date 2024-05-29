package Utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {
	
	public Object[][] readExcel() throws IOException
	{
	//	String file=new String(Files.readAllBytes(Paths.get("C:\\Users\\khushbu_basene\\OneDrive - SintecMedia Ltd\\Desktop\\TestDataExcel.xlsx")));
		
	//	FileReader red=new FileReader("C:\\Users\\khushbu_basene\\OneDrive - SintecMedia Ltd\\Desktop\\TestDataExcel.xlsx");
		
	
		File file=new File("TestDataExcel.xlsx");
		
		FileInputStream str=new FileInputStream(file.toString());
		
		System.out.println("file data is" +str);
		XSSFWorkbook book=new XSSFWorkbook(str);

		XSSFSheet sheet=book.getSheet("ExcelPOM");
		
		int totalRow=sheet.getLastRowNum()+1;
		System.out.println("total row is: "+totalRow);
		
		int totalColumn=sheet.getRow(1).getLastCellNum();
		System.out.println("total column is: "+totalColumn);
				
		Object [][] obj=new Object [totalRow][totalColumn];
		
		for(int i=1;i<totalRow;i++)
		{
			for(int j=0;j<totalColumn;j++)
			{
				
				obj[i][j]=sheet.getRow(i).getCell(j).toString();
				System.out.println(obj[i][j]);
			}
			System.out.println();
		}
		
		return obj;
	}

}
