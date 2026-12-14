import java.util.HashSet;
import java.util.Scanner;

/**
 * commonduplicates
 */
public class containduplicates {
    public boolean containduplicateshashset(int[] arr){
        HashSet<Integer> set = new HashSet<>();
        for(int num : arr){
            if(set.contains(num)){
                return true;
            }
            set.add(num);
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1, 2, 3, 1};
        containduplicates c = new containduplicates();
        System.out.println(c.containduplicateshashset(arr));
        sc.close();
    }
    
}