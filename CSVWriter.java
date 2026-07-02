import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class CSVWriter {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("new_students.csv"))) {

            System.out.print("Masukkan jumlah data: ");
            int jumlah = input.nextInt();
            input.nextLine();

            bw.write("NIM,NAMA,UMUR,PRODI");
            bw.newLine();

            for (int i = 1; i <= jumlah; i++) {

                System.out.println("\nData Mahasiswa ke-" + i);

                System.out.print("NIM   : ");
                String nim = input.nextLine();

                System.out.print("Nama  : ");
                String nama = input.nextLine();

                System.out.print("Umur  : ");
                String umur = input.nextLine();

                System.out.print("Prodi : ");
                String prodi = input.nextLine();

                bw.write(nim + "," + nama + "," + umur + "," + prodi);
                bw.newLine();
            }

            System.out.println("\nData berhasil disimpan!");

        } catch (IOException e) {
            e.printStackTrace();
        }

        input.close();
    }
}