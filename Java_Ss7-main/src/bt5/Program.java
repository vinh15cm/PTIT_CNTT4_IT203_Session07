package bt5;

public class Program {
    public static void main(String[] args) {

        double score = 8.5;

        if (score >= Config.MIN_SCORE && score <= Config.MAX_SCORE) {
            System.out.println("Diem hop le");
        } else {
            System.out.println("Diem khong hop le");
        }

        System.out.println("Max = " + Config.MAX_SCORE);
        System.out.println("Min = " + Config.MIN_SCORE);
    }
}
