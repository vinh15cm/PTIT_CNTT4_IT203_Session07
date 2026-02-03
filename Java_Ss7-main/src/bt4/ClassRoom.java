package bt4;

public class ClassRoom {

    static double classFund = 0;
    String studentName;

    public ClassRoom(String studentName) {
        this.studentName = studentName;
    }

    public void payFund(double amount) {
        classFund += amount;
        System.out.println(studentName + " da dong " + amount);
    }

    public static void showFund() {
        System.out.println("Tong quy lop: " + classFund);
    }
}
