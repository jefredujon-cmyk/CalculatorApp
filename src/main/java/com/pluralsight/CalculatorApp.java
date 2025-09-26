package com.pluralsight;

import java.util.Scanner;

public class CalculatorApp {
    public static void main(String[] args) {

        //create the scanner so we can use it to capture
        //user input
        Scanner myScanner = new Scanner(System.in);

        //present the user with the first question
        //Enter the first number:
        System.out.print("Enter the first number:");

        //capture the users response
        int firstNum = myScanner.nextInt();

        //present the user with the second  question
        //Enter the first number:
        System.out.print("Enter the second number:");

        //capture the users response
        int secondNum = myScanner.nextInt();

        //Menu
        /*
       Possible Calculations:
       (A)dd
       (S)ubtract
       (M)ultiply
       (D)ivide
       Select an option:M
         */
        System.out.println("Possible Calculations:");
        System.out.println("\t(A)dd");
        System.out.println("\t(S)ubtract");
        System.out.println("\t(M)ultiply");
        System.out.println("\t(D)ivide");
        System.out.print("Please select an option: ");

//store what action they chose from the menu
        String action = myScanner.nextLine();

        int result = firstNum *  secondNum ;

        //print the result
        System.out.println(firstNum + " * " + secondNum + " = " + result);

    }
}
