package org.example.week3.d5.e1;

import java.util.Scanner;

public class E1SwitchClass {
    public static void main(String[] args) {
        // Create a Scanner object to read input

        Scanner input=new Scanner(System.in);

        // Print prompt for user to enter the name of the instructor

        System.out.println("Enter name of the instructor");
        // Capture the instructor name input

        String instructorName=input.nextLine();
        String responsbility;

        switch (instructorName) {
            case "Asghar":
                responsbility = "Will take care of Java assignment";
                break;
            case "Sohail":
                responsbility = "Will take care of SDLC assignment";
                break;
            case "Moazzam":
                responsbility= "Will take care of Selenium Assignment";
                break;
            case "Asel":
                responsbility = "Will take care of every assignment";
                break;
            default:
                responsbility = "Invalid instructor selected";
        }

        // Determine the responsibility based on the instructor's name using a switch statement

        // Print the responsibility

        System.out.println(responsbility);

        input.close();



    }
}
