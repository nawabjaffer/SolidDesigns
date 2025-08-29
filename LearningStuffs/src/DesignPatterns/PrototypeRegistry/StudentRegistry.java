package DesignPatterns.PrototypeRegistry;

import java.util.HashMap;
import java.util.Map;

public class StudentRegistry {

    Map<BatchType,Student> studentRegistry;
    StudentRegistry() {
        this.studentRegistry = new HashMap<>();
    }

    void addStudent(Student s) {
        //its a template to reuse the batch type students again and again
        studentRegistry.put(s.getBatch(), s);
    }

    Student getStudent(Student s) {
        return studentRegistry.get(s.getBatch());
    }


    Student getClonedStudent(Student s) {
        return studentRegistry.get(s.getBatch()).copy();
    }


}
