import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

final class PenyimpananCSV {

    private static final String FILE_CSV = "data_nilai.csv";

    private PenyimpananCSV() {
    }

    static void simpanKeCSV() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_CSV))) {
            for (int i = 0; i < DataMahasiswa.jumlah; i++) {
                pw.println(DataMahasiswa.nim[i] + ";" + DataMahasiswa.nama[i] + ";"
                        + DataMahasiswa.tugas[i] + ";" + DataMahasiswa.uts[i] + ";"
                        + DataMahasiswa.uas[i]);
            }
            System.out.println("Data tersimpan ke " + FILE_CSV + " ("
                    + DataMahasiswa.jumlah + " baris).");
        } catch (IOException e) {
            System.out.println("  ! Gagal menyimpan file: " + e.getMessage());
        }
    }

    static void muatDariCSV() {
        File file = new File(FILE_CSV);
        if (!file.exists()) {
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String baris;
            while ((baris = br.readLine()) != null && DataMahasiswa.jumlah < DataMahasiswa.MAKS) {
                String[] bagian = baris.split(";");
                if (bagian.length == 5) {
                    int indeks = DataMahasiswa.jumlah;
                    DataMahasiswa.nim[indeks] = bagian[0];
                    DataMahasiswa.nama[indeks] = bagian[1];
                    DataMahasiswa.tugas[indeks] = Double.parseDouble(bagian[2]);
                    DataMahasiswa.uts[indeks] = Double.parseDouble(bagian[3]);
                    DataMahasiswa.uas[indeks] = Double.parseDouble(bagian[4]);
                    DataMahasiswa.hitungUlang(indeks);
                    DataMahasiswa.jumlah++;
                }
            }
            System.out.println("Memuat " + DataMahasiswa.jumlah + " data dari " + FILE_CSV);
        } catch (IOException | NumberFormatException e) {
            System.out.println("  ! File CSV tidak dapat dibaca sepenuhnya: " + e.getMessage());
        }
    }
}
