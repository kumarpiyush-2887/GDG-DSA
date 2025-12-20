package Set_2;
// Question codeforces _ 443A


import java.util.*;
public class CodeForces_443A_Anton_Letters{
    public static void main(String[] args) {
        Scanner gb = new Scanner(System.in);
        String str = gb.nextLine();
        char[]arr = new char[str.length()/3];
        int n=1;
        for(int i=0;i<arr.length;i++){
            arr[i] = str.charAt(n);
            n+=3;
        }
        
        Arrays.sort(arr);
        int count = 0;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]!=arr[i+1]){
                count++;
            }
        }
        //System.out.println(Arrays.toString(arr));
        if(arr.length == 0){
            System.out.println(count);
        }
        else{
            System.out.println(count+1);
        }
        gb.close();
    }
}