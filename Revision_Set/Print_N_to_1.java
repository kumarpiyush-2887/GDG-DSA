package Revision_Set;
import java.util.*;
public class Print_N_to_1 {
    static void printNos(int N) {
        // code here
        if(N==1){
            System.out.println(N);
            return;
        }
        System.out.print(N+" ");
        printNos(N-1);
    }

    public static void main(String[] args) {
        Scanner gb = new Scanner(System.in);
        System.out.println("Enter N");
        printNos(gb.nextInt());
        gb.close();
    }
}
