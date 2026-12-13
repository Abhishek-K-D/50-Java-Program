import java.util.Scanner;

public class grade_calculator {

    public static Object[] CalculateGrade(String marks) {

        String[] arr = marks.trim().split("\\s+");
        int sum = 0;

        for(int i = 0; i < arr.length; i++) {
            sum += Integer.parseInt(arr[i]);
        }

        double average = (double) sum / arr.length;
        String grade;

        if(average >= 90) {
            grade = "A";
        }
        else if(average >= 80) {
            grade = "B";
        }
        else if(average >= 70) {
            grade = "C";
        }
        else if(average >= 60) {
            grade = "D";
        }
        else {
            grade = "Fail";
        }

        return new Object[]{average, grade};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String marks = sc.nextLine();

        Object[] result = CalculateGrade(marks);

        System.out.println("Average: " + result[0]);
        System.out.println("Grade: " + result[1]);

        sc.close();
    }
}
