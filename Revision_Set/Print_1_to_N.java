package Revision_Set;
import java.util.*;
public class Print_1_to_N {
    static void printTillN(int N) {
        if (N == 0) {
            return;
        }
        printTillN(N - 1);
        System.out.print(N + " ");
    }

    public static void main(String[] args) {
        Scanner gb = new Scanner(System.in);
        System.out.println("Enter N:");
        printTillN(gb.nextInt());
        gb.close();
    }
}
