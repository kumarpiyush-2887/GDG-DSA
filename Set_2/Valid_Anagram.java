// Valid Anagram. submitted on Leetcode, pasting the soln here
//Tried bubble sort for sorting, it was showing error so have to directly use Arrays.sort
package Set_2;
import java.util.*;
public class Valid_Anagram {


/*public static void bubbleSort(char[]ch){
        for(int i=0;i<ch.length;i++){
            for(int j=0;j<ch.length-1-i;j++){
                if(ch[j]>ch[j+1]){
                    char temp = ch[j];
                    ch[j] = ch[j+1];
                    ch[j+1] = temp;
                }
            }
        }
    } */


    public static boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        char[]s1 = new char[s.length()];
        char[]t1 = new char[t.length()];

        for(int i=0;i<s.length();i++){
            s1[i] = s.charAt(i);
            t1[i] = t.charAt(i);
        }

        Arrays.sort(s1);Arrays.sort(t1);

        return Arrays.equals(s1,t1);

    }

    public static void main(String[] args) {
        Scanner gb = new Scanner(System.in);
        String s = gb.nextLine();
        String t = gb.nextLine();
        System.out.println(isAnagram(s,t));
        gb.close();
    }
}