/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package моrtgagecalculator.java;

import java.text.NumberFormat;
import java.util.Scanner;

/**
 *
 * @author peterpetrov
 */
public class МоrtgageCalculatorJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        int principalAmount;
        double interestRate;
        int loanDuration;
        
        //UI layer
        
        Scanner scanner = new Scanner (System.in);
        
        while (true){
            System.out.print("Please enter the the principal amount: ");
            principalAmount = scanner.nextInt();
                if (principalAmount >= 1_000 && principalAmount <= 1_000_000)
                    break;
            System.out.println("Amount must be between 1000 and 1000000");
        }
        
        while (true){
            System.out.print("Please enter the the interest rate: ");
            interestRate = scanner.nextDouble();
                 if (interestRate > 0 && interestRate < 30)
                    break;
            System.out.println("Amount must be greater than 0 and less than 30");
        }
        
        while (true){
            System.out.print("Please enter the the loan duration (in years): ");
            loanDuration = scanner.nextByte();
                 if (loanDuration > 0 && loanDuration < 30)
                    break;
            System.out.println("Amount must be greater than 1 and less than 30");
        }
        
        //Logic layer
        
        int loanDurationMonths = loanDuration * 12;
        
        double monthlyInterestRate = (interestRate / 100) / 12;
        
        double powResult = Math.pow((1 + monthlyInterestRate), loanDurationMonths);
        double monthlyPayments = principalAmount * (monthlyInterestRate * powResult) / (powResult - 1);
        
        NumberFormat currency = NumberFormat.getCurrencyInstance();
        String monthlyPaymentsCurrency = currency.format(monthlyPayments);
        
        //Result layer
        
        System.out.println("Your monthly payments will be: " + monthlyPaymentsCurrency);
    }
    
}
