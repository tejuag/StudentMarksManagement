
public class StudentMarks {

    public int calculateTotal(int m1, int m2, int m3) {
        return m1 + m2 + m3;
    }

    public double calculateAverage(int total) {
        return total / 3.0;
    }

    public String checkResult(double average) {
        if (average >= 35) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }

    public static void main(String[] args) {

        StudentMarks s = new StudentMarks();

        int total = s.calculateTotal(80, 70, 90);

        double average = s.calculateAverage(total);

        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);
        System.out.println("Result: " + s.checkResult(average));
    }
}
