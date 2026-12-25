import java.util.Scanner;

public class Quiz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String question = "What is capital of Malaysia?";
        String answer = "Kuala Lumpur";
        int score = 0;

        System.out.println("Welcome to Vijayan Quiz");
        System.out.println(question);
        System.out.print("Your answer: ");
        String userAnswer = sc.nextLine().trim();

        if (userAnswer.equalsIgnoreCase(answer)) {
            System.out.println("Correct!");
            score++;
        } else {
            System.out.println("Wrong. Correct answer: " + answer);
        }
        System.out.println("Score: " + score + "/1");
        sc.close();
    }
}
