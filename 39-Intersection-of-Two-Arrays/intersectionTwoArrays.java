import java.util.Arrays;
import java.util.HashSet;

/**
 * intersectionTwoArrays
 */
public class intersectionTwoArrays {
    public int[] intersectionOfTwoArrays(int[] arr1 , int[] arr2){
        HashSet<Integer> set = new HashSet<>(); 
        HashSet<Integer> result = new HashSet<>();
        for(int num : arr1){
            set.add(num);
        }
        for(int num : arr2){
                if(set.contains(num)){
                    result.add(num);
                }
        }
        int[] ans = new int[result.size()];
        int i = 0;
        for(int num : result){
            ans[i++] = num;
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr1 = {1,2,2,1};
        int[] arr2 = {2,2};
        intersectionTwoArrays i = new intersectionTwoArrays();
        System.out.println(Arrays.toString(i.intersectionOfTwoArrays(arr1, arr2)));
    }
}