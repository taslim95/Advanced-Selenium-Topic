package TestNG.TestNG;

import org.testng.annotations.Test;

public class GroupAttribute {
	@Test(groups="software Company",description ="Software Companies") 
	public void infosys() {
		System.out.println("Infosys");
	}
	
	@Test(groups="software Company",description ="Software Companies") 
	public void TCS() {
		System.out.println("TCS");
	}
	
	@Test(groups="software Company",description ="Software Companies") 
	public void Wipro() {
		System.out.println("Wipro");
	}
	@Test(groups="automobile Company",description ="Automobile Company")
	public void Maruti() {
		System.out.println("MARUTI");
	}
	@Test(groups="automobile Company",description ="Automobile Company")
	public void TATA() {
		System.out.println("TATA");
	}
}
