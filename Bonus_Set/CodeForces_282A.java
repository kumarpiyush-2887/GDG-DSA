package Bonus_Set;
import java.util.*;
public class CodeForces_282A{
    public static void main(String[] args) {
        Scanner gb = new Scanner(System.in);
        int x=0;
        //System.out.println("Enter number of terms:");
        int n = gb.nextInt();
        gb.nextLine();
        //System.out.println("Enter the executing statement:");
        String[] statement = new String[n];
        for(int i=0;i<statement.length;i++){
            statement[i] = gb.nextLine();
            char ch = statement[i].charAt(0);
            if(Character.isLetter(ch)){
                if(statement[i].charAt(1)=='+'){
                    x++;
                }
                else{
                    x--;
                }
            }
            else if(ch=='+'){
                ++x;
            }
            else{
                --x;
            }
        }
        System.out.println(x);
        gb.close();
    }
}