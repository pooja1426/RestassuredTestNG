package commonmethods;

import org.testng.annotations.DataProvider;

public class Data_Providers {
	
	@DataProvider
	
	public Object[][] requestdata(){
		return new Object[][] {{"Pooja","SDET"},{"abc","QA"},{"xyz","Dev"}};
		
	}
	

}
