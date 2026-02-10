package Bonus_Set;
import java.util.*;
public class CodeForces_1368A {
    public static void main(String[] args) {
        Scanner gb = new Scanner(System.in);
        //System.out.println("Enter number of test cases:");
        int test = gb.nextInt();
        int[] numOfSteps = new int[test];
        for(int i=0;i<test;i++){
            //System.out.println("Enter a and b:");
            int a = gb.nextInt();
            int b = gb.nextInt();
            //System.out.println("Enter value of n:");
            int n = gb.nextInt();
            
            while(a<=n && b<=n){
                if(a<b){
                    a+=b;
                }
                else{
                    b+=a;
                }
                numOfSteps[i]++;
            }
        }

        for(int i=0;i<test;i++){
            System.out.println(numOfSteps[i]);
        }
        gb.close();
    }
}
