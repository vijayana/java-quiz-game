import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class Quiz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Question> questions = new ArrayList<>();
        questions.add(new Question("What is capital of Malaysia?", "Kuala Lumpur"));
        questions.add(new Question("2 + 2 = ?", "4"));
        questions.add(new Question("Java keyword to create object?", "new"));
        questions.add(new Question("Color of sky on clear day?", "blue"));
        questions.add(new Question("How many days in a week?", "7"));
        Collections.shuffle(questions);

        int score = 0;
        System.out.println("Welcome to Vijayan Quiz");
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println("\nQ" + (i + 1) + ": " + q.text);
            System.out.print("Your answer: ");
            if (q.check(sc.nextLine())) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong. Correct answer: " + q.answer);
            }
        }
        int percent = score * 100 / questions.size();
        String grade;
        if (percent >= 80) grade = "A - Excellent";
        else if (percent >= 60) grade = "B - Good";
        else if (percent >= 40) grade = "C - Keep practicing";
        else grade = "D - Try again";

        System.out.println("\nFinal Score: " + score + "/" + questions.size() + " = " + percent + "%");
        System.out.println("Grade: " + grade);
        sc.close();
    }
}
