public class flowchartC {
    public static void main(String[] args) {
        // Flowchart C: rata-rata tiap pertanyaan
        double[][] nilai = new double[10][6];

        System.out.println("\n=== Rata-rata Tiap Pertanyaan ===");
        for (int j = 0; j < 6; j++) {
            double total = 0;

            for (int i = 0; i < 10; i++) {
                total = total + nilai[i][j];
            }

            double rataPertanyaan = total / 10;
            System.out.println("Pertanyaan " + (j + 1) + ": " + rataPertanyaan);
        }
    }
}
