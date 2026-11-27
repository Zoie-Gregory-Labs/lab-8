import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ReportGenerator {

    public static void outputEmployees(ArrayList<Employee> employees, String filename) {

        File directory = new File("/tmp/reports");
        if (!directory.exists()) {
            directory.mkdirs();
        }

        File report = new File(directory, filename);

        try (FileWriter writer = new FileWriter(report)) {

            writer.write("# Manager Salaries Report\n\n");
            writer.write("| Employee Number | First Name | Last Name | Salary |\n");
            writer.write("|---|---|---|---:|\n");

            if (employees != null) {
                for (Employee emp : employees) {
                    writer.write("| " + emp.getEmpNo()
                        + " | " + emp.getFirstName()
                        + " | " + emp.getLastName()
                        + " | " + emp.getSalary() + " |\n");
                }
            }

            System.out.println("Report generated: " + report.getAbsolutePath());

        } catch (IOException e) {
            System.out.println("Could not generate report: " + e.getMessage());
        }
    }
}
