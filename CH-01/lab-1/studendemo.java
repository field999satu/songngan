public class studendemo {

    public static void main(String[] args) {

        student student = new student();
        student.name = "Alice";
        student.score = 85;

        student student2 = new student();
        student2.name = "field";
        student2.score = 50;

        student student3 = new student();
        student3.name = "nay";
        student3.score = 70;

        String grade = student.calculateGrade();
        System.out.println(student.name + ":" + grade);
        String grade2 = student2.calculateGrade();
        System.out.println(student2.name + ":" + grade2);
        String grade3 = student3.calculateGrade();
        System.out.println(student3.name + ":" + grade3);
    }
}