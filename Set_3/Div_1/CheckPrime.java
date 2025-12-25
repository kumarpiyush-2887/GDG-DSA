package Set_3.Div_1;
import java.util.*;
public class CheckPrime {
    static boolean isPrime(int n) {
        // code here
        if(n==1){
            return false;
        }
        for(int i=2;i<=(int)(Math.sqrt(n));i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner gb = new Scanner(System.in);
        int num = gb.nextInt();
        System.out.println(isPrime(num));
        gb.close();
    }
}

