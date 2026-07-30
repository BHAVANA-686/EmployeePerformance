import java.util.*;

class Employee {
    String name;
    String department;
    double productivity, attendance, teamwork;
    double score;
    String rating;

    Employee(String name, String department, double productivity, double attendance, double teamwork) {
        this.name = name;
        this.department = department;
        this.productivity = productivity;
        this.attendance = attendance;
        this.teamwork = teamwork;

        // Weighted Performance Score
        score = (0.5 * productivity) + (0.3 * attendance) + (0.2 * teamwork);

        // Assign Rating
        if (score >= 90)
            rating = "Excellent";
        else if (score >= 75)
            rating = "Good";
        else if (score >= 60)
            rating = "Average";
        else
            rating = "Poor";
    }
}

public class EmployeePerformance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine();

        Employee[] emp = new Employee[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEmployee " + (i + 1));

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Department: ");
            String dept = sc.nextLine();

            System.out.print("Productivity (0-100): ");
            double p = sc.nextDouble();

            System.out.print("Attendance (0-100): ");
            double a = sc.nextDouble();

            System.out.print("Teamwork (0-100): ");
            double t = sc.nextDouble();
            sc.nextLine();

            emp[i] = new Employee(name, dept, p, a, t);
        }

        // Display Performance
        System.out.println("\nEmployee Performance");
        System.out.println("---------------------------------------------");
        for (Employee e : emp) {
            System.out.printf("%s | Dept: %s | Score: %.2f | Rating: %s\n",
                    e.name, e.department, e.score, e.rating);
        }

        // Sort by Score (Descending)
        Arrays.sort(emp, (e1, e2) -> Double.compare(e2.score, e1.score));

        System.out.println("\nTop Three Employees");
        int limit = Math.min(3, n);
        for (int i = 0; i < limit; i++) {
            System.out.printf("%d. %s - %.2f\n",
                    i + 1, emp[i].name, emp[i].score);
        }

        // Department-wise Average Score
        HashMap<String, Double> total = new HashMap<>();
        HashMap<String, Integer> count = new HashMap<>();

        for (Employee e : emp) {
            total.put(e.department,
                    total.getOrDefault(e.department, 0.0) + e.score);
            count.put(e.department,
                    count.getOrDefault(e.department, 0) + 1);
        }

        System.out.println("\nDepartment-wise Average Score");
        for (String dept : total.keySet()) {
            double avg = total.get(dept) / count.get(dept);
            System.out.printf("%s : %.2f\n", dept, avg);
        }

        sc.close();
    }
}