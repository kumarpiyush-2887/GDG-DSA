package Revision_Set;

import java.util.Scanner;

public class Factorial_N {
    static int factorial(int n) {
        // code here
        if(n==0 || n==1){
            return 1;
        }
        int fact = n * factorial(n-1);
        return fact;
        
    }

    public static void main(String[] args) {
        Scanner gb = new Scanner(System.in);
        System.out.println("Enter N:");
        System.out.println("Factorial is: "+factorial(gb.nextInt()));
        gb.close();
    }
}
