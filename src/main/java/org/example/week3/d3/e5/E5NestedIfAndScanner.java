package org.example.week3.d3.e5;

import java.util.Scanner;

public class E5NestedIfAndScanner {
    public static void main(String[] args) {

// Note: Less comments in this File so that slowly you can start writing code independently.

// Car Rental Eligibility Checker - Step-by-Step Guide

// Step 1: Create a Scanner object.

        Scanner input=new Scanner(System.in);

// Step 2: Ask the user for their age.

        System.out.println("How old are you?");
        int age=input.nextInt();

// Step 3: Ask the user if they have a valid driver's license.
        System.out.println("Do you have a valid driver's license?");
        boolean license=input.nextBoolean();

// Step 4: Check if the user is eligible to rent a car.

        if (age >+18) {
            if (license)
                System.out.println("You are eligible to rent a car");
        } else {
            System.out.println("You are NOT eligible");
        }

        input.close();


    }
}
