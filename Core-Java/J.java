import java.util.Arrays;

class Solutionsum {
    public int[] runningSum(int[] nums) {
        int sum = 0;
        int[] newarray = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            nums[i] = sum + nums[i];
            sum = nums[i];
            newarray[i] = sum;


        }
        return newarray;
    }
}
    class J{
        public static void main(String args[]){
            int[] nums = { 1,2,3,4};
            Solutionsum display = new Solutionsum();
            int[] result = display.runningSum(nums);
            System.out.println(Arrays.toString(result));


        }
    }
