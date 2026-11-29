import java.util.Scanner;

public class Tugas20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int[][] nilai = new int[10][6];

        for (int i = 0; i < 10; i++) {
            System.out.println("Responden ke-" + (i + 1));

            for (int j = 0; j < 6; j++) {
                System.out.print("Nilai pertanyaan " + (j + 1) + " (1-5): ");
                nilai[i][j] = sc.nextInt();

                if (nilai[i][j] < 1 || nilai[i][j] > 5) {
                    System.out.println("Nilai harus antara 1 dan 5. Program berhenti.");
                    sc.close();
                    return;
                }
            }
        }
        System.out.println("\n=== Rata-rata Tiap Responden ===");
        for (int i = 0; i < 10; i++) {
            double total = 0;

            for (int j = 0; j < 6; j++) {
                total = total + nilai[i][j];
            }

            double rataResponden = total / 6;
            System.out.println("Responden ke-" + (i + 1) + ": " + rataResponden);
        }

        System.out.println("\n=== Rata-rata Tiap Pertanyaan ===");
        for (int j = 0; j < 6; j++) {
            double total = 0;

            for (int i = 0; i < 10; i++) {
                total = total + nilai[i][j];
            }

            double rataPertanyaan = total / 10;
            System.out.println("Pertanyaan " + (j + 1) + ": " + rataPertanyaan);
        }

        sc.close();
    }
}
