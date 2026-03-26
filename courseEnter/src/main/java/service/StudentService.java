package service;

import repository.StudentRepository;
import entity.Student;

public class StudentService {

    StudentRepository repo = new StudentRepository();

    public void register(Student s) { repo.registerStudent(s); }
    public void view() { repo.viewStudents(); }
    public void update(Student s) { repo.updateStudent(s); }
    public void delete(int id) { repo.deleteStudent(id); }
}