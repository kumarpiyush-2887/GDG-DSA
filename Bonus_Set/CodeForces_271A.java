package Bonus_Set;
import java.util.*;
public class CodeForces_271A {
    public static void main(String[] args) {
        Scanner gb = new Scanner(System.in);
        //System.out.println("Enter a year with distinct digits:");
        int oldYear = gb.nextInt();
        int[]year = new int[4];
        for(int i=oldYear+1;i<=9000;i++){
            int idx = 0;
            for(int j=i;j!=0;j/=10){
                int dig = j%10;
                year[idx++] = dig;
            }
            boolean isDistinct = true;
            Arrays.sort(year);
            for(int j=0;j<3;j++){
                if(year[j] == year[j+1]){
                    isDistinct = false;
                }
            }
            if(isDistinct){
                System.out.println(i);;
                System.exit(0);
            }
        }
        gb.close();
    }
}
