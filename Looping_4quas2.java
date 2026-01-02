// 4.Read Input Until User Says “No”
// Ask user:
// “Do you want to continue? (y/n)”
//Repeat do-while user enters 'y'.


package com.index;

import java.util.Scanner;

public class Looping_4quas2 {

	public static void main(String[] args) {

       Scanner obj=new Scanner(System.in);
       
        char choice;
        

        do {
            System.out.println("Program is running...");
            System.out.print("Do you want to continue? (y/n): ");
            choice = obj.next().charAt(0);

        } while (choice == 'y');
        
        System.out.println("Program stopped");

	}

}
