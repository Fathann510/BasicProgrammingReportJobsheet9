import java.util.Scanner;

public class AverageScoreArray12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of students: ");
        int numStudents = input.nextInt();
        while(numStudents <= 0){
            System.out.print("Must be at least 1 student. Enter again: ");
            numStudents = input.nextInt();
        }
        int[] studentScores = new int[numStudents];
        int total = 0;
        double average;

        for(int i = 0; i < studentScores.length; i++){
            System.out.print("Enter the score for student #" + (i + 1) + ":");
            studentScores[i] = input.nextInt();
            total += studentScores[i];

        }
        
        average = (double) total / studentScores.length;
        System.out.println("Total Score: " + total);
        System.out.println("Average: " + average);

        int highest = studentScores[0];
        int lowest = studentScores[0];
        for(int i = 1; i < studentScores.length; i++){
            if(studentScores[i] > highest)
                highest = studentScores[i];
            if(studentScores[i] < lowest)
                lowest = studentScores[i];
        }
        System.out.println("Highest Score: " + highest);
        System.out.println("Lowest Score: " + lowest);

        String category;
        if(average >= 85){
            category = "EXCELLENT";
        } else if(average >= 70){
            category = "GOOD";
        } else {
            category = "NEEDS IMPROVEMENT";
        }
        System.out.println("Class Grade: " + category);

        int passedStudent = 0;
        for(int i = 0; i < studentScores.length; i++){
            if(studentScores[i] >= 70){
                passedStudent++;
            }
        }
        System.out.println("Students that passed (>= 70): " + passedStudent);

        input.close();
    }
}