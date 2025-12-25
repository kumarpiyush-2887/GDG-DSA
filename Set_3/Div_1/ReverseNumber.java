package Set_3.Div_1;
import java.util.*;
public class ReverseNumber {
    public static int reverseDigits(int n) {
        // Code here
        int rev = 0;
        for(int i=n;i!=0;i/=10){
            int dig = i%10;
            rev = rev*10 + dig;
        }
        return rev;
    }

    public static void main(String[] args) {
        Scanner gb = new Scanner(System.in);
        int num = gb.nextInt();
        System.out.println(reverseDigits(num));
        gb.close();
    }
}

