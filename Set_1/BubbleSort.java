package Set_1;
public class BubbleSort {

    //Bubble Sort for ascending order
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

    //Bubble Sort for descending order
    public static void bubbleSortDescending(int[]arr){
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
        int[]A = {24, 12, 10, 56, 32, 48, 87, 75, 45};
        bubbleSortAscending(A);

        for(int i=0;i<A.length;i++)
            System.out.print(A[i]+"\t");
        System.out.println();

        bubbleSortDescending(A);
        for(int i=0;i<A.length;i++)
            System.out.print(A[i]+"\t");
        System.out.println();
    }
}
