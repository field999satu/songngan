
public class student {
    private String name;
    private double score;

    public student(String name, double score) {
        this.name = name;
        this.score = score;
    }

    public String calculateGrade() {
        if (score >= 80) {
            return "A";
        } else if (score >= 70) {
            return "B";
        } else if (score >= 60) {
            return "c";
        } else if (score >= 50) {
            return "d";
        } else {
            return "F";
        }
    }

    public void displayinfo() {
        System.out.println("name: " + name);
        System.out.println("score: " + score);
        System.out.println("grade: " + calculateGrade());
    }

}