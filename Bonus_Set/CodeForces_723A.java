package Bonus_Set;
import java.util.*;
public class CodeForces_723A {
    public static void main(String[] args) {
        Scanner gb = new Scanner(System.in);
        int[]coordinates = new int[3];
        for(int i=0;i<3;i++){
            //System.out.println("Enter x coordinates:")
            coordinates[i] = gb.nextInt();
        }
        Arrays.sort(coordinates);
        int diff1 = coordinates[1] - coordinates[0];
        int diff2 = coordinates[2] - coordinates[1];
        int finalAnswer = diff1 + diff2;
        System.out.println(finalAnswer);
        gb.close();
    }
}
