public class Question {
    String text;
    String answer;
    String[] options;

    Question(String text, String answer, String... options) {
        this.text = text;
        this.answer = answer;
        this.options = options;
    }

    boolean check(String userAnswer) {
        return userAnswer.trim().equalsIgnoreCase(answer);
    }

    void show() {
        System.out.println(text);
        char letter = 'A';
        for (String opt : options) {
            System.out.println(letter + ". " + opt);
            letter++;
        }
    }
}
