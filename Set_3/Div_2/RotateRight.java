package Set_3.Div_2;

public class RotateRight {
    public static void rotate(int[] arr, int k) {
        int[] temp = new int[k];
        int l = arr.length;

        k = k%l;
        
        for(int i=0;i<k;i++){
            temp[i] = arr[l-k+i];
        }

        for (int i = l - k - 1; i >= 0; i--) {
            arr[i + k] = arr[i];
        }

        for(int i=0;i<k;i++){
            arr[i] = temp[i];
        }
    }

    public static void main(String[] args) {
        int[]arr = {2, 5, 7, 1, 8, 10, 12, 1};
        rotate(arr, 5);

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}
