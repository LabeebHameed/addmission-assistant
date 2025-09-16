import java.util.ArrayList;
import java.util.List;

public class User {
    private String id;
    private String name;
    private String email;
    private List<Application> applications;

    public User(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.applications = new ArrayList<>();
    }

    public void applyToCollege(College college, Course course) {
        Application app = new Application(this, college, course);
        applications.add(app);
        college.addApplication(app);
    }

    public List<Application> getApplications() {
        return applications;
    }

    @Override
    public String toString() {
        return name + " (" + email + ")";
    }
}
