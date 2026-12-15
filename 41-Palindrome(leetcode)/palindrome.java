/**
 * palindrome
 */
public class palindrome {
    public boolean palindrome_check(String s){
        int left = 0;
        int right = s.length() - 1;
        while(left < right){
            char a = s.charAt(left);
            char b = s.charAt(right);
            
            if(a >= 'A' && a <= 'Z') a = (char)(a + 32);
            if(b >= 'A' && b <= 'Z') b = (char)(b + 32);

            if(!(a>= 'a' && a<= 'z') || (a>= '0' && a <= '9')){
                left++;
                continue;
            }
            if(!(b>='a' && b<='z') || (b >= '0' && b <= '9')){
                right--;
                continue;
            }
            
            // ----------------------
            // while(left < right && !Character.isLetterOrDigit(s.charAt(left))){
            //     left++;
            // }
            // while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
            //     right--; 
            // }
            // if(Character.toLowerCase(s.charAt(left))!=Character.toLowerCase(s.charAt(right))){
            //     return false;
                
            // }


            
            left++;
            right--;
        }
        return true;

    }

    public static void main(String[] args) {
        String s = "A man, a plan, a canal: Panama";
        palindrome p = new palindrome();
        System.out.println(p.palindrome_check(s));
    }
}