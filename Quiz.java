import java.util.Scanner;

public class Quiz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] questions = {
            "What is capital of Malaysia?",
            "2 + 2 = ?",
            "Java keyword to create object?",
            "Color of sky on clear day?",
            "How many days in a week?"
        };
        String[] answers = {"Kuala Lumpur", "4", "new", "blue", "7"};
        int score = 0;

        System.out.println("Welcome to Vijayan Quiz");
        for (int i = 0; i < questions.length; i++) {
            System.out.println("\nQ" + (i + 1) + ": " + questions[i]);
            System.out.print("Your answer: ");
            String userAnswer = sc.nextLine().trim();
            if (userAnswer.equalsIgnoreCase(answers[i])) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong. Correct answer: " + answers[i]);
            }
        }
        System.out.println("\nFinal Score: " + score + "/" + questions.length);
        sc.close();
    }
}
