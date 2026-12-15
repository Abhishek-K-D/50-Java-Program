import java.util.Arrays;

/**
 * reverse
 */
public class reverse {
    public void reverseString(char[] c) {

        int left = 0;
        int right = c.length - 1;

        while (left < right) {
            char temp = c[left];
            c[left] = c[right];
            c[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        char[] c = {'h','e','l','l','o'};
        reverse rev = new reverse();
        rev.reverseString(c);
        System.out.print(c);
    }
}