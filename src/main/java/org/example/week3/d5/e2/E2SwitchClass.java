package org.example.week3.d5.e2;

import java.util.Scanner;

public class E2SwitchClass {
    public static void main(String[] args) {
        // No comments are provided here, so you can write the code independently.
        // If you encounter issues, review the previous exercises.
        // Re-watch the recorded videos on "switch statements".
        // If you continue facing issues, please ask the Technical Support team.

        Scanner input=new Scanner(System.in);

        System.out.println("Enter the type of meal (1 for breakfast, 2) for lunch, 3 for dinner):");
        int mealType=input.nextInt();

        double price=0.0;

        switch (mealType) {
            case 1:
                price = 5.00;
                break;
            case 2:
                price =10.00;
                break;
            case 3:
                price =15.00;
                break;
            default:
                System.out.println("Invalid meal type entered.");
        }

        System.out.println("Price of your meal is $" +price);

        input.close();





    }
}
