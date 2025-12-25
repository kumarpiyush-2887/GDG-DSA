package Set_3.Div_1;
import java.util.*;
public class CountDigits {
    public static int countDigits(int n) {
        // code here
        int count = 0;
        for(int i=n;i!=0;i/=10){
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner gb = new Scanner(System.in);
        int num = gb.nextInt();
        System.out.println(countDigits(num));
        gb.close();
    }
}

