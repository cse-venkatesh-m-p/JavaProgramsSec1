package com.elseifprograms;

public class Calculator {

	public static void main(String[] args) {
	    int choice = 2;
        int a = 10, b = 5;

        if(choice == 1) {
            System.out.println("Addition = " + (a + b));
        }
        else if(choice == 2) {
            System.out.println("Subtraction = " + (a - b));
        }
        else if(choice == 3) {
            System.out.println("Multiplication = " + (a * b));
        }
        else {
            System.out.println("Invalid Choice");
        }
	}
}
