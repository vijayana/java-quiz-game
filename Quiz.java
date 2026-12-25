import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.io.*;

public class Quiz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Question> questions = new ArrayList<>();
        questions.add(new Question("Capital of Malaysia?", "B", "Penang", "Kuala Lumpur", "Johor", "Ipoh"));
        questions.add(new Question("2 + 2 = ?", "C", "3", "5", "4", "22"));
        questions.add(new Question("Java keyword to create object?", "A", "new", "make", "create", "object"));
        questions.add(new Question("Color of sky?", "D", "green", "red", "yellow", "blue"));
        questions.add(new Question("Days in a week?", "B", "5", "7", "6", "10"));
        Collections.shuffle(questions);

        String highName = "None";
        int highScore = 0;
        try {
            BufferedReader in = new BufferedReader(new FileReader("highscore.txt"));
            String[] p = in.readLine().split(",");
            highName = p[0];
            highScore = Integer.parseInt(p[1]);
            in.close();
        } catch (Exception e) { }
        System.out.println("High Score: " + highName + " " + highScore + "/" + questions.size());
        System.out.print("Your name: ");
        String name = sc.nextLine();
        int score = 0;
        System.out.println("Welcome to Vijayan Quiz");
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.print("\nQ" + (i + 1) + ": ");
            q.show();
            System.out.print("Your answer (A-D): ");
            if (q.check(sc.nextLine())) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong. Correct answer: " + q.answer);
            }
        }
        int percent = score * 100 / questions.size();
        String grade = percent >= 80 ? "A - Excellent" : percent >= 60 ? "B - Good" : percent >= 40 ? "C - Keep practicing" : "D - Try again";
        System.out.println("\nFinal Score: " + score + "/" + questions.size() + " = " + percent + "%");
        System.out.println("Grade: " + grade);
        if (score > highScore) {
            System.out.println("NEW HIGH SCORE!");
            try {
                PrintWriter out = new PrintWriter("highscore.txt");
                out.println(name + "," + score);
                out.close();
            } catch (IOException e) { System.out.println("Save error"); }
        } else {
            System.out.println("High Score still: " + highName + " " + highScore);
        }
        sc.close();
    }
}
