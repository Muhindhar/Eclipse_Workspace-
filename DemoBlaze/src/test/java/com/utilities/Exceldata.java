package com.utilities;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Exceldata {
	
		@DataProvider(name = "testdata",parallel=true)
		public Object[][] getData() {
		    return new Object[][] {
		        {"Muhindhar", "muhi122181"}
		    };
		}
		@DataProvider(name = "Invalid",parallel=true)
		public Object[][] getData1() {
		    return new Object[][] {
		        {"Muhindhar", "122181"}
		    };
		}

}
