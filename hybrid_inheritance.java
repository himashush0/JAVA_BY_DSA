interface Exam {
    void showExamMarks();
}

interface Sports {
    void showSportsPoints();
}

class Result implements Exam, Sports {
    int examMarks;
    int sportsPoints;

    Result(int examMarks, int sportsPoints) {
        this.examMarks = examMarks;
        this.sportsPoints = sportsPoints;
    }

    public void showExamMarks() {
        System.out.println("Exam Marks: " + examMarks);
    }   
    public void showSportsPoints() {
        System.out.println("Sports Points: " + sportsPoints);
    }

    void displayResult() {
        showExamMarks();
        showSportsPoints();

        int total = examMarks + sportsPoints;
        System.out.println("Combined Score: " + total);
    }
}

public class hybrid_inheritance {
    public static void main(String[] args) {
        Result r = new Result(85, 15);
        r.displayResult();
    }
}
