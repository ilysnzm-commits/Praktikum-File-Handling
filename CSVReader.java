import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CSVReader {
    public static void main(String[] args) {

        String csvFile = "students.csv";
        String line;
        String csvSplitBy = ",";
        int jumlahBaris = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {

            while ((line = br.readLine()) != null) {

                // Lewati header
                if (jumlahBaris == 0) {
                    jumlahBaris++;
                    continue;
                }

                String[] student = line.split(csvSplitBy);

                System.out.println(
                        student[0] + " | " +
                        student[1] + " | " +
                        student[2] + " | " +
                        student[3]);

                jumlahBaris++;
            }

            System.out.println("\nJumlah data mahasiswa = " + (jumlahBaris - 1));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}