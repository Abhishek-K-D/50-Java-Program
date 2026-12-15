/**
 * slidingWindow
 */
public class slidingWindow {
    public int slidingwindow(int[] nums , int k){
        int sum = 0;
        int max = 0;
        for(int i = 0 ; i < k ; i++){
            sum += nums[i];
        }
        max = sum;
        for(int i = k ; i < nums.length ; i++){
            sum = sum - nums[i - k] + nums[i];
            max = Math.max(max, sum);
        }
        return max;
    }

    public static void main(String[] args) {
        int[] nums = {2, 1, 5, 1, 3, 2};
        int k = 3;
        slidingWindow sw = new slidingWindow();
        System.out.println(sw.slidingwindow(nums , k));
    }
}