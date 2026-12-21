
abstract class Question {

    String questionText;
    final int maxMarks;
    Question(String questionText, int maxMarks) {
        this.questionText = questionText;
        this.maxMarks = maxMarks;
    }

    abstract int evaluateAnswer(String answer);
    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + maxMarks);
    }
}

class MCQQuestion extends Question {

    String correctAnswer;

    MCQQuestion(String questionText, int maxMarks,
                String correctAnswer) {
        super(questionText, maxMarks);
        this.correctAnswer = correctAnswer;
    }

    @Override
    int evaluateAnswer(String answer) {
        if (answer.equalsIgnoreCase(correctAnswer)) {
            return maxMarks;
        } else {
            return 0;
        }
    }
}

class DescriptiveQuestion extends Question {

    DescriptiveQuestion(String questionText, int maxMarks) {
        super(questionText, maxMarks);
    }

    @Override
    int evaluateAnswer(String answer) {
        if (answer.length() >= 50) {
            return maxMarks;
        } else if (answer.length() >= 20) {
            return maxMarks / 2;
        } else {
            return 0;
        }
    }
}

public class OnlineExaminationPlatform {

    public static void main(String[] args) {
        MCQQuestion mcq = new MCQQuestion(
            "What is the capital of India?",
            2,
            "Delhi"
        );

        DescriptiveQuestion descriptive = new DescriptiveQuestion(
            "Explain Object Oriented Programming.",
            10
        );


        String mcqAnswer = "Delhi";

        String descriptiveAnswer =
            "Object Oriented Programming is a programming approach " +
            "based on classes and objects. It uses inheritance, " +
            "polymorphism, abstraction and encapsulation.";
        System.out.println("===== MCQ QUESTION =====");
        mcq.displayQuestion();
        System.out.println("Student Answer: " + mcqAnswer);
        System.out.println("Marks Obtained: " +
                           mcq.evaluateAnswer(mcqAnswer));

        System.out.println("\n===== DESCRIPTIVE QUESTION =====");
        descriptive.displayQuestion();
        System.out.println("Student Answer: " + descriptiveAnswer);
        System.out.println("Marks Obtained: " +
                           descriptive.evaluateAnswer(descriptiveAnswer));
    }
}
