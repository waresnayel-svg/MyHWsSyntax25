package org.example.week2.d5.e1;

public class E1ElseIf {
    public static void main(String[] args) {

        // Declare a variable `day` (of type `int`) and assign it a value of 3.
        // If day equals 1, print "Monday: Attend classes."
        // Else if day equals 2, print "Tuesday: Library visit."
        // Else if day equals 3, print "Wednesday: Group study session."
        // Else if day equals 4, print "Thursday: Lab work."
        // Else if day equals 5, print "Friday: Sports day."
        // Else if day equals 6, print "Saturday: Free day for hobbies."
        // Else if day equals 7, print "Sunday: Family time."
        // Print the day and corresponding activity in the format: "Day <day>: <activity>"

        int day=3;

        if (day == 1) {
            System.out.println("Day " + day + ": Monday: Attend classes.");

        } else if (day == 2){
            System.out.println("Day " + day + ": Tuesday: Library visit.");

        } else if (day == 3){
            System.out.println("Day " + day + ": Wednesday: Group study session.");

        } else if (day == 5){
            System.out.println("Day" + day + ": Friday: Sports day.");

        } else if (day == 6){
            System.out.println("Day" + day + ": Saturday: Free day for hobbies.");

        } else if (day == 7){
            System.out.println("day" + day + ": Sunday: Family time.");



        }


    }
}
