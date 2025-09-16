public class Application {
    private User user;
    private College college;
    private Course course;
    private String status;

    public Application(User user, College college, Course course) {
        this.user = user;
        this.college = college;
        this.course = course;
        this.status = "Pending";
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return user + " applied to " + college.getName() + " for " + course.getName() + " | Status: " + status;
    }
}
