//Qustion codeforces 236A
package Set_2;
import java.util.*;
public class CodeForces_236A_Boy_Girl {
    public static void main(String[] args) {
        Scanner gb = new Scanner(System.in);
        String str = gb.nextLine();
        char[]arr = new char[str.length()];
        for(int i=0;i<arr.length;i++){
            arr[i] = str.charAt(i);
        }
        
        Arrays.sort(arr);
        int count = 0;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]!=arr[i+1]){
                count++;
            }
        }
        if(arr.length!=0){
            if((count+1)%2 == 0){
                System.out.println("CHAT WITH HER!");
            }
            else{
                System.out.println("IGNORE HIM!");
            }
        }
        gb.close();
    }
}