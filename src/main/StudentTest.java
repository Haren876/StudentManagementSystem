
package main;

import dao.StudentDAO;

public class StudentTest {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        dao.displayStudents();
    }
}
