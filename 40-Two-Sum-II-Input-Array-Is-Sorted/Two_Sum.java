import java.util.Arrays;

/**
 * Two_Sum
 */
public class Two_Sum {
    public int[] twosum(int[] nums , int target){
        int left = 0;
        int right = nums.length -1;
        while(left < right){
            int sum = nums[left] + nums[right];
            if(sum == target){
                return new int[]{left+1, right+1};
            }else if(sum < target){
                left++;
            }
            else{
                right--;
            }
        }
        return new int[]{};
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 4, 6, 8, 9};
        int target = 10;
        Two_Sum s = new Two_Sum();
        System.out.println(Arrays.toString(s.twosum(nums, target)));
    }
}