package day2;

import java.util.Scanner;

public class HollowSquare {
    public static void main(String[] args) {
        int n,i,j;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size:");
        n = sc.nextInt();
        for (int i1= 1; i1 <= n; i1++) {
            for (int j1 = 1; j1 <= n; j1++) { 
                
                if (i1 == 1 || i1 == n || j1 == 1 || j1 == n) {
                    System.out.print("* "); 
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println(); 
        }
    }
}