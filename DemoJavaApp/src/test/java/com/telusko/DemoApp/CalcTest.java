package com.telusko.DemoApp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class CalcTest {
	
	@Test
	void testCase() 
	{
		Calc c1 = new Calc();
		int actualResult = c1.divide(10, 2);
		int expectedResult = 5;
			
		assertEquals(expectedResult , actualResult);	
	}
}
