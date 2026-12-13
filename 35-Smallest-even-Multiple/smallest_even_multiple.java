import java.util.Scanner;

/**
 * smallest_even_multiple
 */
public class smallest_even_multiple {

    public static int findsmallestevenmultiple(int n){
        for(int i = n ; ; i+=n){
            if(i % 2 == 0){
                return i;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(findsmallestevenmultiple(n));
        sc.close();
    }
}