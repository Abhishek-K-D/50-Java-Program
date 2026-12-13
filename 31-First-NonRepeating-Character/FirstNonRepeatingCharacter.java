import java.util.*;

public class FirstNonRepeatingCharacter {

    static int findFirstNonRepeatingCharacter(String s) {

        for (int i = 0; i < s.length(); i++) {

            int count = 0;

            for (int j = 0; j < s.length(); j++) {

                if (s.charAt(i) == s.charAt(j))
                    count++;
            }

            if (count == 1) 
                // return String.valueOf(s.charAt(i));
                return i;
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        System.out.println(findFirstNonRepeatingCharacter(s));

        sc.close();
    }
}