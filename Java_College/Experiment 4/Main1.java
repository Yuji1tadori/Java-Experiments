class Student {
    String name;
    int roll_no;
}

public class Main1 {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "John";
        s1.roll_no = 2;

        System.out.println("Student Name: " + s1.name);
        System.out.println("Roll Number: " + s1.roll_no);
    }
}
