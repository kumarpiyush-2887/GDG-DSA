package Set_3.Div_1;
import java.util.*;
public class Palindrome {
    public static boolean isPalindrome(int x) {
        String str = Integer.toString(x);
        int l = str.length();
        for(int i=0;i<l/2;i++){
            if(str.charAt(i)!=str.charAt(l-1-i)){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner gb = new Scanner(System.in);
        int num = gb.nextInt();
        System.out.println(isPalindrome(num));
        gb.close();
    }
}

