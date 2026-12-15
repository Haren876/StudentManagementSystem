
package main;

import dao.StudentDAO;

public class InsertStudentTest {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        dao.addStudent(
                "Rahul",
                "rahul@gmail.com",
                21,
                89.5,
                1);
    }
}
