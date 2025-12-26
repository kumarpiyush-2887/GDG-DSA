package Set_3.Div_2;

public class MoveZeroesLast {
    public static void moveZeroes(int[] nums) {
        int len = nums.length;
        int[] temp = new int[len];
        int idx = 0;
        for(int i=0;i<len;i++){
            if(nums[i]!=0){
                temp[idx++] = nums[i];
            }
        }

        for(int i=0;i<len;i++){
            nums[i] = temp[i];
        }
    }

    public static void main(String[] args) {
        int[]arr = {1, 2, 3, 4, 0, 3, 0, 7, 9, 10};
        moveZeroes(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
