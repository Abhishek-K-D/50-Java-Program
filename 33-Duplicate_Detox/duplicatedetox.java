import java.util.Scanner;

/**
 * duplicatedetox
 */
public class duplicatedetox {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        
        StringBuilder result = new StringBuilder();
        
        for(int i = 0 ; i < s.length(); i++){
            int n = result.length();

            if(n > 0 && result.charAt(n - 1) == s.charAt(i)){
                result.deleteCharAt(n - 1);
            }else{
                result.append(s.charAt(i));
            }
        }
        System.out.println(result.toString());
        sc.close();
    }
}