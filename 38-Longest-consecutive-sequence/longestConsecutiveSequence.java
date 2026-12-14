import java.util.HashSet;

/**
 * longestConsecutiveSequence
 */
public class longestConsecutiveSequence {
    public int longestConsecutive(int[] arr){
        HashSet<Integer> set = new HashSet<>();
        int longest= 0;
        for(int num : arr){
            set.add(num);
        }
        for(int num : arr){
            if(!set.contains(num - 1)){
                int current = num;
                int count = 1;
                while(set.contains(current + 1)){
                    current++;
                    count++;
                }
                longest = Math.max(longest, count);
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        int[] arr = {100, 1, 200, 3, 4, 2};
        longestConsecutiveSequence c = new longestConsecutiveSequence();
        System.out.println(c.longestConsecutive(arr));
    }
}