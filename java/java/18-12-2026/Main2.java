
class Examination {

    public void calculateResult() {
        System.out.println("General Examination Result");
    }


    public static void displayType() {
        System.out.println("General Examination");
    }


    public void displayMarks(int marks) {
        System.out.println("Marks (integer): " + marks);
    }

    public void displayMarks(double marks) {
        System.out.println("Marks (decimal): " + marks);
    }
}

class TheoryExamination extends Examination {

    double writtenMarks;
    double internalMarks;

    TheoryExamination(double written, double internal) {
        writtenMarks = written;
        internalMarks = internal;
    }

    @Override
    public void calculateResult() {
        double result = (writtenMarks * 0.80)
                      + (internalMarks * 0.20);

        System.out.println("Theory Examination Result: " + result);
    }


    public static void displayType() {
        System.out.println("Theory Examination");
    }
}

class PracticalExamination extends Examination {

    double practicalMarks;
    double vivaMarks;

    PracticalExamination(double practical, double viva) {
        practicalMarks = practical;
        vivaMarks = viva;
    }

    @Override
    public void calculateResult() {
        double result = (practicalMarks * 0.60)
                      + (vivaMarks * 0.40);

        System.out.println("Practical Examination Result: " + result);
    }
}

class ProjectExamination extends Examination {

    double projectMarks;
    double presentationMarks;

    ProjectExamination(double project, double presentation) {
        projectMarks = project;
        presentationMarks = presentation;
    }

    @Override
    public void calculateResult() {
        double result = (projectMarks * 0.70)
                      + (presentationMarks * 0.30);

        System.out.println("Project Examination Result: " + result);
    }
}

public class Main2 {

    public static void main(String[] args) {

        Examination[] exams = new Examination[3];

        exams[0] = new TheoryExamination(80, 90);
        exams[1] = new PracticalExamination(90, 80);
        exams[2] = new ProjectExamination(85, 95);

        System.out.println("UNIVERSITY EXAMINATION RESULTS");
        System.out.println("--------------------------------");

        for (int i = 0; i < exams.length; i++) {
            exams[i].calculateResult();
        }

        System.out.println("\n--- STATIC METHOD HIDING ---");

        Examination e = new TheoryExamination(80, 90);

        
        e.displayType();

        TheoryExamination.displayType();

        System.out.println("\n--- METHOD OVERLOADING ---");

        Examination obj = new Examination();

        obj.displayMarks(85);
        obj.displayMarks(85.5);

        System.out.println("\n--- CONSTRUCTOR EXECUTION ---");

        TheoryExamination t = new TheoryExamination(80, 90);
        System.out.println("Theory object created successfully.");
    }
}
