package service;

import repository.CourseRepository;

public class CourseService {

    CourseRepository repo = new CourseRepository();

    public void add(String name, int seats) { repo.addCourse(name, seats); }
    public void view() { repo.viewCourses(); }
    public void update(int id, String name, int seats) { repo.updateCourse(id, name, seats); }
    public void delete(int id) { repo.deleteCourse(id); }
}