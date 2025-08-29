package com.calculator;

import java.util.Scanner;
public class Calculator {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        boolean continueCalc = true;

	        while (continueCalc) {
	            try {
	                System.out.print("Enter first number: ");
	                double num1 = Double.parseDouble(sc.nextLine());

	                System.out.print("Enter second number: ");
	                double num2 = Double.parseDouble(sc.nextLine());

	                System.out.print("Enter operation (+, -, *, /): ");
	                String op = sc.nextLine();

	                double result = 0;
	                switch (op) {
	                    case "+":
	                        result = num1 + num2;
	                        break;
	                    case "-":
	                        result = num1 - num2;
	                        break;
	                    case "*":
	                        result = num1 * num2;
	                        break;
	                    case "/":
	                        if (num2 == 0) {
	                            throw new ArithmeticException("Division by zero is not allowed.");
	                        }
	                        result = num1 / num2;
	                        break;
	                    default:
	                        System.out.println("Invalid operation! Use +, -, *, or /.");
	                        continue;
	                }

	                System.out.println("Result: " + result);

	            } catch (NumberFormatException e) {
	                System.out.println("Invalid input! Please enter numeric values only.");
	            } catch (ArithmeticException e) {
	                System.out.println("Error: " + e.getMessage());
	            } catch (Exception e) {
	                System.out.println("Unexpected error: " + e.getMessage());
	            }

	            System.out.print("Do you want to perform another calculation? (y/n): ");
	            String choice = sc.nextLine();
	            if (!choice.equalsIgnoreCase("y")) {
	                continueCalc = false;
	            }
	        }

	        sc.close();
	        System.out.println("Calculator closed.");
	    }
}
