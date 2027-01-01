public class StudentDemo {
    public static void main(String[] args) {
        Student asha = new Student("Asha", 82);
        Student ravi = new Student("Ravi", 30);

        asha.printReport();
        ravi.printReport();
    }
}

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    boolean hasPassed() {
        return marks >= 35;
    }

    void printReport() {
        String result = hasPassed() ? "Pass" : "Needs practice";
        System.out.println(name + ": " + marks + " (" + result + ")");
    }
}
