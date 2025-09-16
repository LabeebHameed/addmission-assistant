public class Course {
    private String code;
    private String name;
    private int durationYears;

    public Course(String code, String name, int durationYears) {
        this.code = code;
        this.name = name;
        this.durationYears = durationYears;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return code + " - " + name + " (" + durationYears + " years)";
    }
}
