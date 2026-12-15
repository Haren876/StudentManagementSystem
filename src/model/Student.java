
package model;

public class Student {

    private int studentId;
    private String name;
    private String email;
    private int age;
    private double marks;
    private int deptId;

    public Student(int studentId, String name, String email,
            int age, double marks, int deptId) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.age = age;
        this.marks = marks;
        this.deptId = deptId;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

    public double getMarks() {
        return marks;
    }

    public int getDeptId() {
        return deptId;
    }
}
