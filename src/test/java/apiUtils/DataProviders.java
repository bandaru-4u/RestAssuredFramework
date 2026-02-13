package apiUtils;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name="Data")
	public Object[][] getAllData() throws IOException
	{
		String filePath=System.getProperty("user.dir")+"/src/test/resources/Data.xlsx";
		XLUtility xl = new XLUtility(filePath);
		return xl.getSheetData("Users");
	}
	
	
	@DataProvider(name="Users")
	public Object[] getUsersData() throws IOException
	{
		String filePath=System.getProperty("user.dir")+"/src/test/resources/Data.xlsx"	;
		XLUtility xl = new XLUtility(filePath);
		Object[][] data=xl.getSheetData("Users");
		int j = xl.getColNo("UserName");
		Object[] users=new Object[data.length];
		
		for(int i=0;i<data.length;i++)
		{
			users[i]=data[i][j];
		}
		
		return users;
		
	}
}
