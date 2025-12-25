package Set_3.Div_1;
import java.util.*;
public class Armstrong {

    static int power(int a, int b){
        return (int)(Math.pow(a,b));
    }
    
    static int countDigits(int n){
        int c = 0;
        for(int i=n;i!=0;i/=10){
            c++;
        }
        return c;
    }

    static boolean armstrongNumber(int n) {
        // code here
        int cd = countDigits(n);
        int sum = 0;
        for(int i=n;i!=0;i/=10){
            int dig = i%10;
            sum = sum + power(dig,cd);
        }
        
        return sum==n;
    }

    public static void main(String[] args) {
        Scanner gb = new Scanner(System.in);
        int num = gb.nextInt();
        System.out.println(armstrongNumber(num));
        gb.close();
    }
}

