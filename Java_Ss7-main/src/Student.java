//bt1
public class Student {
    String id;
    String name;
    static int totalStudent = 0;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        totalStudent++;
    }

    public void showInfo() {
        System.out.println("Ma SV: " + id);
        System.out.println("Ten SV: " + name);
    }

    public static void showTotal() {
        System.out.println("Tong so sinh vien da tao: " + totalStudent);
    }

    public static void main(String[] args) {
        Student s1 = new Student("SV01", "An");
        Student s2 = new Student("SV02", "Binh");
        Student s3 = new Student("SV03", "Cuong");

        s1.showInfo();
        s2.showInfo();
        s3.showInfo();

        Student.showTotal();
    }
}
