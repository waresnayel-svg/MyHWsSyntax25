package org.example.week4.d4.e7;

import java.util.Scanner;

public class E7ForLoop {
    public static void main(String[] args) {
        // Heads up! This can be a bit tricky.
        // Create a Scanner object to read input from the console


        // Prompt the user to enter a value for x


        // Use a for loop that starts with i = 0 and continues while i < x
        // Inside the loop, print the value of i followed by a space

        Scanner input=new Scanner(System.in);
        System.out.println("Please print value of the x");
        int x=input.nextInt();

        for (int i=0; i<x; i++) {
            System.out.println(i + " ");
        }

        input.close();



    }
}
