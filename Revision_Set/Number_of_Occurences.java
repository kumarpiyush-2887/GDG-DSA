package Revision_Set;

public class Number_of_Occurences {
    static int countFreq(int[] arr, int target) {
        // code here
        int count = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i] == target){
                count ++;
            }
        }
        return count;
    }

    
}
