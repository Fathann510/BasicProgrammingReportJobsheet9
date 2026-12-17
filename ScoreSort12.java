import java.util.Arrays;

public class ScoreSort12 {
    public static void main(String[] args) {
        int[] scores = {78, 65, 90, 55, 88, 72};
        for(int i = 0; i < scores.length - 1; i++){
            for(int j = 0; j < scores.length - 1 - i; j++){
                if(scores[j] > scores[j + 1]){
                    int temp = scores[j];
                    scores[j] = scores[j + 1];
                    scores[j + 1] = temp;
                }
            }
        }
        System.out.println("Sorted scores: " + Arrays.toString(scores));

        // Modify the program to Descending (largest to smallest)
        int[] scores2 = {78, 65, 90, 55, 88, 72};
        for (int i = 0; i < scores2.length - 1; i++) {
            for (int j = 0; j < scores2.length - 1 - i; j++) {
                if (scores2[j] < scores2[j + 1]) {
                    int temp = scores2[j];
                    scores2[j] = scores2[j + 1];
                    scores2[j + 1] = temp;
                }
            }
        }
        System.out.println("Descending Sorted Scores: " + Arrays.toString(scores2));
    }
}
