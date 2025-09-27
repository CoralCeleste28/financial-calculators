package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Declare Variables
        Scanner scanner = new Scanner(System.in); // Scanner Variable to use in main and pass to methods
        char userInput;

        System.out.println("""
                Pick a Calulator:  
                (M) Mortgage Calculator
                (F) Future Value Calculator
                (P) Present Value Calculator
                """);
        System.out.print("Enter:  ");
        userInput = scanner.nextLine().toUpperCase().charAt(0);

        if (userInput == 'M') {
            mortgageMinusInsuranceAndTax(scanner);
            // Use this first if as an example of how the other if's should look.
        } else if (userInput == 'F') {

        } else if (userInput == 'P') {

        } else {
            System.out.println("Invalid Input");
        }

    }
    public static double mortgageMinusInsuranceAndTax(Scanner scanner) {
        // Local Variables for use IN METHOD ONLY (YOU CAN MAKE IT WORK)
        double principal;
        double interestRate;
        double loanLengthYears;
    }


}
