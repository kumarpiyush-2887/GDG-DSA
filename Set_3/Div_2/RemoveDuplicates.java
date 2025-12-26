package Set_3.Div_2;

public class RemoveDuplicates {
    public static int removeDuplicates(int[] nums) {
        int idx=0;
        int l = nums.length;
        for(int j=1;j<l;j++){
            if(nums[idx] != nums[j]){
                nums[idx++ +1] = nums[j];
            }
        }
        return idx+1;
    }

    public static void main(String[] args) {
        int[]arr = {1, 1, 2, 3, 4, 5, 5, 7, 7, 10};
        int numAfterRemoving = removeDuplicates(arr);
        System.out.println(numAfterRemoving);
    }
}
