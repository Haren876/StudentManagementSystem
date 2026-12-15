
package main;

import dao.StudentDAO;

public class UpdateStudentTest {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        // Update Rahul's marks from 89.5 to 95.0
        dao.updateMarks(6, 95.0);
    }
}
