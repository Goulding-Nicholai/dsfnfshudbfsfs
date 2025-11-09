// userStudent class to instantiate and test
public class userStudent {
    public static void main(String[] args) {
        // Instantiate the Student_Report class with hardcoded values from the sample
        Student_Report student = new Student_Report("11007", 80.0, 75.0, 65.0);
        
        // Print the report
        student.print_report();
    }
}