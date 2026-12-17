import java.util.Scanner;

public class Assignment112 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of student : ");
        int n = input.nextInt();

        while(n <= 0){
            System.out.print("Invalid input. Enter the number of student: ");
            n = input.nextInt();
        }
        
        int scores[] = new int[n];
        int total = 0;
        for(int i = 0; i < scores.length; i++){
            System.out.print("Enter score for student " + (i + 1) + ": ");
            scores[i] = input.nextInt();
            total += scores[i];
        }
        double average = (double) total / n;
        int highest = scores[0];
        int lowest = scores[0];
        for (int i = 1; i < n; i++) {
            if (scores[i] > highest) {
                highest = scores[i];
            }
            if (scores[i] < lowest) {
                lowest = scores[i];
            }
        }

        System.out.println("================================");
        System.out.println("Average score: " + average);
        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);

        for(int i = 0; i < n; i++){
            String status = (scores[i] > 70) ? "Passed" : "Failed";
            System.out.println("Student " + (i + 1) + ": " + scores[i] + " - " + status);
        }
    }
}