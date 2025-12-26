package Set_3.Div_2;

import java.util.*;

public class LuckyNumber {
    public static boolean isLucky(int n){
        int[]luckynos = {4, 7, 44, 47, 74, 77, 444, 447, 474, 477, 744, 747, 774, 777};
        for(int i=0;i<luckynos.length;i++){
            if(n%luckynos[i] == 0){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner gb = new Scanner(System.in);
        int num = gb.nextInt();
        if(isLucky(num)){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
        gb.close();
    }
}
