class student {
    String name;
    double score;

    String calculateGrade() {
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

    void displayinfo() {
        System.out.println("name: " + name);
        System.out.println("score: " + score);
        System.out.println("grade: " + calculateGrade());
    }

}