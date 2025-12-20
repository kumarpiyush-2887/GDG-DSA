package Set_1;
import java.util.*;
public class CodeForces_160A {

    public static void sortDescending(int[]arr){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length-1-i;j++){
                if(arr[j]<arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }
    
    public static void main(String[] args) {
        Scanner gb = new Scanner(System.in);
        System.out.println("Enter number of coins:");
        int nc = gb.nextInt();
        int[]coins = new int[nc];
        int totalValue = 0;
        System.out.println("Enter value of the coins:");
        for(int i=0;i<nc;i++){
            coins[i] = gb.nextInt();
            totalValue += coins[i];
        }

        sortDescending(coins);

        int myCoins = 0, i=0;
        while(myCoins <= totalValue-myCoins){
            myCoins += coins[i];
            i++;
        }

        System.out.println("Coins picked: "+(i));
        gb.close();
        


    }
}
