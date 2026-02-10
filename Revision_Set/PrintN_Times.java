package Revision_Set;
import java.util.*;
public class PrintN_Times {
    static void printGfg(int N) {
        // code here
        if(N==1){
            System.out.println("GFG");
            return;
        }
        System.out.print("GFG ");
        printGfg(N-1);
    }

    public static void main(String[] args) {
        Scanner gb = new Scanner(System.in);
        System.out.println("Enter number of times:");
        printGfg(gb.nextInt());
        gb.close();
    }
}
