import java.util.ArrayList;

class Course {
    private String code;
    private String title;
    public Course(String code, String title) { ... }
    public String getCode() { return code; }
}

class Teacher {
    private String name;
    private ArrayList<Course> courses = new ArrayList<>();

    public void addCourse(Course c) { courses.add(c); }
    public void removeCourse(String code) { ... }
    public Course getCourse(int index) { return courses.get(index); }
    public void sortCourses() { ... }
    public void clearCourses() { courses.clear(); }
}