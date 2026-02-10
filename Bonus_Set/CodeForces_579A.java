package Bonus_Set;
import java.util.*;
public class CodeForces_579A {
    public static void main(String[] args) {
        Scanner gb = new Scanner(System.in);
        //System.out.println("Enter number of bacteria you want to see:");
        int x = gb.nextInt();
        System.out.println(Integer.bitCount(x));
        gb.close();
    }
}
