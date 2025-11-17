import java.io.*;
import java.util.*;

public class FileSplit {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Masukkan nama file teks: ");
            String fileName = input.nextLine();

            if (!fileName.contains(".")) {
                fileName += ".txt";
            }

            File file = new File(fileName);

            Queue<String> queue = new LinkedList<>();

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                queue.add(line);
            }
            reader.close();

            if (queue.isEmpty()) {
                System.out.println("File kosong!");
                return;
            }

            System.out.print("Masukkan jumlah bagian pemotongan: ");
            int bagian = input.nextInt();

            if (bagian <= 0) {
                System.out.println("Jumlah bagian tidak valid!");
                return;
            }

            int totalBaris = queue.size();
            int barisPerBagian = (int) Math.ceil((double) totalBaris / bagian);

            System.out.println("\nMemotong file menjadi " + bagian + " bagian...");
            System.out.println("Total baris: " + totalBaris);
            System.out.println("Baris per bagian: " + barisPerBagian + "\n");

            for (int i = 1; i <= bagian; i++) {
                String outputName = "output_" + i + ".txt";
                BufferedWriter writer = new BufferedWriter(new FileWriter(outputName));

                int count = 0;
                while (!queue.isEmpty() && count < barisPerBagian) {
                    writer.write(queue.poll());
                    writer.newLine();
                    count++;
                }

                writer.close();
                System.out.println("Bagian " + i + " -> " + outputName);
            }

            System.out.println("\nPemotongan selesai!");

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}
