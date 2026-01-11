class Student {
    int rollNo;
    String name;
    int marks;

    // Constructor
    Student(int r, String n, int m) {
        rollNo = r;
        name = n;
        marks = m;
    }

    void display() {
        System.out.println("Roll No : " + rollNo);
        System.out.println("Name    : " + name);
        System.out.println("Marks   : " + marks);
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Kaushik", 95);
        s1.display();
    }
}
