package com.test;

public class calculator {

	
	//Addition
	public int add(int a, int b) {
		return a+b;
		
	}
	
	//Subtractiom
	public int sub(int a, int b) {
		return a-b;		
	}
	//100 method
	//junit FW--> many anotation-
	
	// Multiplication
    public int mul(int a, int b) {
        return a * b;
    }

    // Division
    public int div(int a, int b) {
        return a / b;
    }

    // Modulus (Remainder)
    public int mod(int a, int b) {
        return a % b;
    }

    // Square
    public int square(int a) {
        return a * a;
    }

    
	public static void main(String[] args) {
		calculator calc = new calculator();
		//Manually Testing-> addition module
		int result = calc.add(10, 15);
		
		if(result == 25) {
			System.out.println("Addition Test passed"); //excepected 
		}else {
			System.out.println("Addition Test Failed"); 
		}
		//expected result --> output we want
		//actual result --> output return by method
		
		//if both are equal
		//excep = actual ===> test pass
		//excep = actual ===>  est failed
		
		//suppose in our application we have 100 methods to test
		//so writing manully if else condidtion for each function/method is difficult
		
		
		//Junit -> java testing fw used to write and excute-- test cases -in automated way
		
		
		//what is Annotation..
		//givig extra info about the code
		//@override
		//@Test ==> used to identify the test method
		//@beforeEach => execuet Before every test
		//@AfterEach => execuet after every test
		
		//pre activity
		//main activity
		//post activity
		
		//module--
		//10/0---> arith exce
		//throw new Exception
		
	}
}
