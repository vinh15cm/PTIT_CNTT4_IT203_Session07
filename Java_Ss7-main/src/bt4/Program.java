package bt4;

public class Program {
    public static void main(String[] args) {

        ClassRoom s1 = new ClassRoom("An");
        ClassRoom s2 = new ClassRoom("Binh");
        ClassRoom s3 = new ClassRoom("Cuong");

        s1.payFund(50);
        s2.payFund(30);
        s3.payFund(20);

        ClassRoom.showFund();
    }
}
