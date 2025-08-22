package mypackage;

import college.students.Student;

public class StudentChild extends Student {
    public void accessProtected() {
        // Here we can access protected because we are a subclass
        displayProtected();
    }
}
