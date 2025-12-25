package Set_3.Div_1;
import java.util.*;
public class GCD_HCF {
    public static int gcd(int a, int b) {
        // code here
        while(b!=0){
            int temp = b;
            b = a%b;
            a = temp;
        }
        
        return a;
    }

    public static void main(String[] args) {
        Scanner gb = new Scanner(System.in);
        int a = gb.nextInt();
        int b = gb.nextInt();
        System.out.println(gcd(a,b));
        gb.close();
    }
}

