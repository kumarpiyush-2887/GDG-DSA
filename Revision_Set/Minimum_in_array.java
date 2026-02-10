package Revision_Set;

public class Minimum_in_array {
    public int findMin(int[] nums) {
        int m = nums[0];
        for(int i=1;i<nums.length;i++){
            m = nums[i]<m?nums[i]:m;
        }
        return m;
    }
}
