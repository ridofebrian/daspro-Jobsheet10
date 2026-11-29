public class flowchartB {
    public static void main(String[] args) {
        int[][] nilai = new int[10][6];

        System.out.println("\n=== Rata-rata Tiap Responden ===");
        for (int i = 0; i < 10; i++) {
            double total = 0;

            for (int j = 0; j < 6; j++) {
                total = total + nilai[i][j];
            }

            double rataResponden = total / 6;
            System.out.println("Responden ke-" + (i + 1) + ": " + rataResponden);
        }

    }
}
