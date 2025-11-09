// Student_Report subclass
public class Student_Report extends Student {
    
    // Constructor
    public Student_Report(String studentNumber, double testResult, double assignmentResult, double examResult) {
        super(studentNumber, testResult, assignmentResult, examResult);
    }
    
    // Implementation of print_report method
    @Override
    public void print_report() {
        // Calculate weightings
        double testWeighting = testResult * 0.25;
        double assignmentWeighting = assignmentResult * 0.25;
        double examWeighting = examResult * 0.50;
        double finalResult = testWeighting + assignmentWeighting + examWeighting;
        
        // Print the report
        System.out.println("STUDENT REPORT");
        System.out.println("*******************************************************************************");
        System.out.println("STUDENT NUMBER: " + studentNumber);
        System.out.println("TEST WEIGHTING: " + testWeighting);
        System.out.println("ASSIGNMENT WEIGHTING: " + assignmentWeighting);
        System.out.println("EXAM WEIGHTING: " + examWeighting);
        System.out.println("FINAL RESULT: " + finalResult + "%");
        System.out.println("*******************************************************************************");
    }
}