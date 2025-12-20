package Set_1;
import java.util.*;
public class CodeForces_339A {
    public static void main(String[] args) {
        Scanner gb = new Scanner(System.in);
        String sum = gb.nextLine();
        String newStr = "";
        for(int i=0;i<sum.length();i+=2){
            newStr += sum.charAt(i);
        }
        char[]ch = newStr.toCharArray();
        int[]nums = new int[newStr.length()];
        for(int i=0;i<newStr.length();i++)
            nums[i] = (int)(ch[i]-'0');

        bubbleSortAscending(nums);
        String res = "";
        for(int i=0;i<newStr.length();i++){
            res = res + nums[i];
            if(i < (newStr.length()-1))
                res = res + "+";
        }

        System.out.println(res);
        gb.close();
    }

    public static void bubbleSortAscending(int[]arr){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }
    
}
