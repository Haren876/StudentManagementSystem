
package main;

import dao.StudentDAO;

public class DeleteStudentTest {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        // Delete Rahul (student ID 6)
        dao.deleteStudent(6);
    }
}
