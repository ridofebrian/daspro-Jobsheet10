import java.util.Scanner;

public class flowchartA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Flowchart A: deklarasi dan input nilai
        int[][] nilai = new int[10][6];

        for (int i = 0; i < 10; i++) {
            System.out.println("Responden ke-" + (i + 1));

            for (int j = 0; j < 6; j++) {
                System.out.print("Nilai pertanyaan " + (j + 1) + " (1-5): ");
                nilai[i][j] = sc.nextInt();

                // Cek nilai antara 1 dan 5, kalau false -> end
                if (nilai[i][j] < 1 || nilai[i][j] > 5) {
                    System.out.println("Nilai harus antara 1 dan 5. Program berhenti.");
                    sc.close();
                    return;
                }
            }
        }

        sc.close();
    }
}