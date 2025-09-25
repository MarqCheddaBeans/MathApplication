package com.pluralsight;

public class MathApp {

    public static void main(String[] args) {

        /*
            Create two variables to represent the salary for Bob and Gary, name them
            bobSalary and garySalary. Create a new variable named
            highestSalary. Determine whose salary is greater using Math.max() and
            store the answer in highestSalary. Set the initial salary variables to any
            value you want. Print the answer (i.e "The highest salary is …")
         */

        //variables to represent bob and garys salary
        int bobSalary =  45000;
        int garySalary = 185000;

        //store the higher salary in the highestSalary variable
        int highestSalary = Math.max(bobSalary, garySalary);

        //print out a sentance with the highest salary
        System.out.println("The highest salary is $" + highestSalary);

        /*
            Find and display the smallest of two variables named carPrice and
            truckPrice. Set the variables to any value you want
         */

        //variables to represent car price and truck price
        double carPrice = 25000.99;
        double truckPrice = 50000.23;

        //store the lowest price in the lowestPrice variable
        double lowestPrice = Math.min(carPrice, truckPrice);

        //print out a sentence with the lowest price
        System.out.println("The lowest price is $"+ lowestPrice);

        /* Find and display the area of a circle whose radius is 7.25
         */

        //variables to represent radius and area
        double radius = 7.25;
        double area = Math.PI * radius * radius; //Math.PI * Math.pow(radius, 2)

        //print a sentence with the area of a circle
        System.out.println("The area of a circle with radius " + radius + " is " + Math.round(area));

        /*
            Find and display the square root a variable after it is set to 5.0
        */

        //create variable for square root
        double num = 5.0;

        //print a sentence with the square root of num
        System.out.println("The square root of " + num + " is " + Math.sqrt(num));

        /*
        Find and display the distance between the points (5, 10) and (85, 50)

        Math.sqrt( Math.pow(x2-x1, 2) + Math.pow(y2-y1, 2) is the formula)
        */

        // variable for x1 , x2 , y1 , y2
        int x1 = 5;
        int x2 = 85;
        int y1 = 10;
        int y2 = 50;

        //calculate the distance
        double distance = Math.sqrt( Math.pow(x2-x1, 2) + Math.pow(y2-y1, 2) );

        System.out.println("The distance between [5,10] and [85, 50] is " + distance);

        /*
        Find and display the absolute (positive) value of a variable after it is set to -3.8
         */

        //variable for number
        double number = -3.8;

        //print absolute positive value
        System.out.println("Absolute value of " + number + " is " + Math.abs(num));

        /*
        Find and display a random number between 0 and 1
         */

        double randomNum = Math.random();

        System.out.println(randomNum + " is a random number between 0 and 1");

        /*

         */

        //create variables for days, hours in day and minutes per hour
        int days = 24;
        int hoursInDay = 24;
        int minPerHour = 60;

        //Math for the minutes
        double totalMinutes = days * hoursInDay * minPerHour;
        //calculate how many milliseconds in days
        int totalMilliseconds = (int) totalMinutes * 60 * 1000;

        System.out.println("There are " + totalMinutes + " minutes in " + days + " days");
        System.out.println("There are " + totalMilliseconds +" milliseconds in " + days + " days");

    }

}
