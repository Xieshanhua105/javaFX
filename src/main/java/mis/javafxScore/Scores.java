package mis.javafxScore;

public class Scores {
    private int chinese;
    private int english;
    private int math;

    public void setScores(int a, int b, int c) {
        chinese = a;
        english = b;
        math = c;
    }

    public double getAverage() {
        return (chinese + english + math) / 3.0;
    }

    public String getGrade() {
        double avg = getAverage();
        String grade;
        if (avg >= 90) {
            grade = "A";
        } else if (avg >= 80) {
            grade = "B";
        } else if (avg >= 70) {
            grade = "C";
        } else if (avg >= 60) {
            grade = "D";
        } else {
            grade = "F";
        }
        return grade;
    }
}