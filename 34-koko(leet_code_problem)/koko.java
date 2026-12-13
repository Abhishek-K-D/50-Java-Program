/**
 * koko
 */
public class koko {

    public static void main(String[] args) {
        int[] piles = {3, 6, 7, 11};
        int h = 8;
        int total = 0;

        for(int i = 0 ; i < piles.length ; i++){
            total += piles[i];
        }
        int speed = (total + h - 1) / h;
        int hours;

        while(true){
            hours = 0;

            for(int i = 0 ; i < piles.length ; i++){
                hours += (piles[i] + speed - 1) / speed;
            }
            if(hours <= h)
                break;
            
            speed++;
        }
        System.out.println(speed);
    }
}