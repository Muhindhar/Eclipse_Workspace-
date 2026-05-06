package Paramaterization.Demo_parameter;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Params {
	@Test
	@Parameters({"val1","val2"})
	public void sum(int val1, int val2) {
	    int finalsum = val1 + val2;
	    System.out.println("The final sum :" + finalsum);
	}
  @Test
  @Parameters({"val1","val2"})
  public void sum2(int val1, int val2) {
	  int finalsum = val1-val2;
	  System.out.println("The final sum :"+finalsum);
  }  
  
}
