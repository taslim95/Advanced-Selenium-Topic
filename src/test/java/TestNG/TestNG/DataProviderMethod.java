package TestNG.TestNG;

import org.testng.annotations.DataProvider;

public class DataProviderMethod {
	//Data Provider always returns Two Dimensional Objects
		//1.India Qutub Minar
		//2.Agra Taj Mahal
		//3.Hyderabad Charminar
		@DataProvider(name ="searchDataSet")
		public Object[][] searchData()//requires return statement
		{
			//create an Object
			Object [][] searchKeyWord =new Object [3][2];
			searchKeyWord[0][0]="India";
			searchKeyWord[0][1]="Qutub Minar";
			
			searchKeyWord[1][0]="Agra";
			searchKeyWord[1][1]="Taj Mahal";
			
			searchKeyWord[2][0]="Hyderabad";
			searchKeyWord[2][1]="Charminar";
			
			 return searchKeyWord;


			
		}

}
