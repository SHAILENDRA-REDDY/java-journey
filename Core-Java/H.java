import java.util.*;
class Solution {
    public int[] twoSum(int[] nums, int target) {
        for(int i = 0 ; i < nums.length ; i++){
            for(int j = i+1 ; j < nums.length ; j++){
                if( nums[i]+nums[j] == target){
                    int[] arr={i,j};
                    return arr;
                }
            }
        }
        return new int[0];
    }
}
public class H{
    public static void main(String[] args){
        Solution add = new Solution();
        int[] nums = {2,7,11,15};
        int[] result = add.twoSum(nums,9);
        System.out.println(Arrays.toString(result));
    }
}