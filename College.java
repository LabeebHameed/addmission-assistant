import java.util.ArrayList;
import java.util.List;

public class College {
    private String id;
    private String name;
    private List<Course> courses;
    private List<Application> applications;

    public College(String id, String name) {
        this.id = id;
        this.name = name;
        this.courses = new ArrayList<>();
        this.applications = new ArrayList<>();
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void addApplication(Application app) {
        applications.add(app);
    }

    public List<Course> getCourses() {
        return courses;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return id + " - " + name;
    }
}
