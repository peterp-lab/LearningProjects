/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fizzbuzz;

import java.util.Scanner;

/**
 *
 * @author peterpetrov
 */
public class FizzBuzz {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String input;

        do {
            System.out.print("Enter a number (or type 'quit' to exit): ");
            input = scanner.next().toLowerCase();

            if (!input.equals("quit")) {
                try {
                    int number = Integer.parseInt(input);

                    if (number % 3 == 0 && number % 5 == 0)
                        System.out.println("FizzBuzz");
                    else if (number % 3 == 0)
                        System.out.println("BUzz");
                    else if (number % 5 == 0)
                        System.out.println("Fizz");
                    else
                        System.out.println(number);

                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number or 'quit' to exit.");
                }
            }

        } while (!input.equals("quit"));

        System.out.println("Goodbye!");
        scanner.close();
        
        
    }
    
}
