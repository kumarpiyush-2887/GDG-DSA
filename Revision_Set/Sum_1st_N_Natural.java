package Revision_Set;

import java.util.Scanner;

public class Sum_1st_N_Natural {
    public static int findSum(int n) {
        // code here
        if(n==0){
            return 0;
        }
        return n+findSum(n-1);
    }

    public static void main(String[] args) {
        Scanner gb = new Scanner(System.in);
        System.out.println("Enter N");
        System.out.println("Sum is: "+findSum(gb.nextInt()));
        gb.close();
    }
}
