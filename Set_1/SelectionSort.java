package Set_1;
public class SelectionSort {

    //Selection sort for increasing 
    public static void selectionSortAscending(int[]arr){
        for(int i=0;i<arr.length;i++){
            int lastIdx = arr.length-1-i;
            int idxOfMax = maxIndex(arr, 0, lastIdx);
            swap(arr, idxOfMax, lastIdx);
        }
    }


    // Selection sort for decreasing
    public static void selectionSortDescending(int[]arr){
        for(int i=0;i<arr.length;i++){
            int idxOfMax = maxIndex(arr, i, arr.length-1);
            swap(arr, idxOfMax, i);
        }
    }

    public static void swap(int[] arr, int idxOfMax, int lastIdx) {
        int temp = arr[idxOfMax];
        arr[idxOfMax] = arr[lastIdx];
        arr[lastIdx] = temp;
    }

    public static int maxIndex(int[] arr, int start, int end) {
        int maxm = start;
        for(int i=start;i<=end;i++){
            maxm = arr[maxm]>arr[i]?maxm:i;
        }
        return maxm;
    }

     public static void displayArray(int[]arr){
        for(int i=0;i<arr.length;i++)
            System.out.print(arr[i]+" ");
        System.out.println();
    }

    public static void main(String[] args) {
        int[]A = {24, 12, 10, 56, 32, 48, 87, 75, 45};
        selectionSortAscending(A);
        displayArray(A);
        

        selectionSortDescending(A);
        displayArray(A);

    }   


    
}
