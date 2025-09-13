package day2;

import java.util.Scanner;

public class DiamondPattern {
    public static void main(String[] args) {

    	Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
   
        int n1 = sc.nextInt();

        for (int i = 1; i <= n1; i++) {
         
            for (int j = 1; j <= n1 - i; j++) {
                System.out.print(" ");
            }
      
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }
            System.out.println(); 
        }

       
        for (int i = n1- 1; i >= 1; i--) {
          
            for (int j = 1; j <= n1 - i; j++) {
                System.out.print(" ");
            }
          
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }
            System.out.println(); 
        }

    }
}