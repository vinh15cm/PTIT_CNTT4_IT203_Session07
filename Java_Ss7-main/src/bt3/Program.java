package bt3;

public class Program {
    public static void main(String[] args) {

        double[] scores = {6.5, 8.0, 4.5};

        System.out.print("Danh sach diem: ");
        for (int i = 0; i < scores.length; i++) {
            System.out.print(scores[i]);
            if (i < scores.length - 1) System.out.print(", ");
        }

        double avg = ScoreUtils.calculateAverage(scores);

        System.out.println("\n\n>> Ket qua xu ly:");
        System.out.printf("- Diem trung binh ca lop: %.2f\n", avg);

        for (double s : scores) {
            if (ScoreUtils.checkPass(s)) {
                System.out.println("- Diem " + s + ": Dat");
            } else {
                System.out.println("- Diem " + s + ": Truot");
            }
        }
    }
}
