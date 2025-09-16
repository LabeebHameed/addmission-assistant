import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create some colleges and courses
        College c1 = new College("C001", "SNMIMT Engineering College");
        College c2 = new College("C002", "MG University Arts College");

        Course cs = new Course("CS101", "Computer Science", 4);
        Course mech = new Course("ME101", "Mechanical Engineering", 4);
        Course bba = new Course("BA101", "Business Administration", 3);

        c1.addCourse(cs);
        c1.addCourse(mech);
        c2.addCourse(bba);

        List<College> colleges = Arrays.asList(c1, c2);

        // ---- User Registration ----
        System.out.println("Welcome to the College Admission System");
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter your email: ");
        String email = sc.nextLine();

        User user = new User("U001", name, email);

        boolean running = true;
        while (running) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. View Colleges");
            System.out.println("2. Apply to a College");
            System.out.println("3. View My Applications");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.println("\nAvailable Colleges:");
                    for (int i = 0; i < colleges.size(); i++) {
                        System.out.println((i + 1) + ". " + colleges.get(i));
                    }
                    break;

                case 2:
                    System.out.println("\nChoose a College:");
                    for (int i = 0; i < colleges.size(); i++) {
                        System.out.println((i + 1) + ". " + colleges.get(i));
                    }
                    int collegeChoice = sc.nextInt() - 1;
                    sc.nextLine();

                    if (collegeChoice < 0 || collegeChoice >= colleges.size()) {
                        System.out.println("Invalid choice.");
                        break;
                    }

                    College selectedCollege = colleges.get(collegeChoice);
                    System.out.println("\nCourses in " + selectedCollege.getName() + ":");
                    List<Course> courses = selectedCollege.getCourses();
                    for (int i = 0; i < courses.size(); i++) {
                        System.out.println((i + 1) + ". " + courses.get(i));
                    }

                    System.out.print("Choose a course: ");
                    int courseChoice = sc.nextInt() - 1;
                    sc.nextLine();

                    if (courseChoice < 0 || courseChoice >= courses.size()) {
                        System.out.println("Invalid choice.");
                        break;
                    }

                    Course selectedCourse = courses.get(courseChoice);
                    user.applyToCollege(selectedCollege, selectedCourse);
                    System.out.println("✅ Application submitted!");
                    break;

                case 3:
                    System.out.println("\nMy Applications:");
                    if (user.getApplications().isEmpty()) {
                        System.out.println("No applications yet.");
                    } else {
                        for (Application app : user.getApplications()) {
                            System.out.println(app);
                        }
                    }
                    break;

                case 4:
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();
    }
}
