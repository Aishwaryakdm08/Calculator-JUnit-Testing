package com.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {

	
	//Junit Runner will responsible to run our test code
	calculator calc = new calculator();
	
	//Addition test

	@Test
	public void testAddition() {		
		
		int excepResult = 15;
		
		int actualResult = calc.add(10, 5);
		
		assertEquals(excepResult,actualResult);		
		
		
	}
	
	@Test
	public void testsubstraction() {		
		
		int excepResult = 5;
		
		int actualResult = calc.sub(10, 5);
		
		assertEquals(excepResult,actualResult);		
		
		
	}
	
	@Test
    public void testMultiplication() {
        int expectedResult = 50;
        int actualResult = calc.mul(10, 5);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testDivision() {
        int expectedResult = 2;
        int actualResult = calc.div(10, 5);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testModulus() {
        int expectedResult = 1;
        int actualResult = calc.mod(10, 3);

        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testSquare() {
        int expectedResult = 25;
        int actualResult = calc.square(5);

        assertEquals(expectedResult, actualResult);
    }
}
	


