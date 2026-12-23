final class TampilanMahasiswa {

    private TampilanMahasiswa() {
    }

    static void tampilkanData() {
        System.out.println("\n--- DAFTAR NILAI MAHASISWA ---");
        if (DataMahasiswa.jumlah == 0) {
            System.out.println("Belum ada data.");
            return;
        }
        cetakHeader();
        for (int i = 0; i < DataMahasiswa.jumlah; i++) {
            cetakBaris(i, i + 1);
        }
        cetakGaris();
    }

    static void cetakGaris() {
        System.out.println("+-----+------------+----------------------+-------+-------+-------+--------+-------+-------------+");
    }

    static void cetakHeader() {
        cetakGaris();
        System.out.printf("| %-3s | %-10s | %-20s | %-5s | %-5s | %-5s | %-6s | %-5s | %-11s |%n",
                "No", "NIM", "Nama", "Tugas", "UTS", "UAS", "Akhir", "Grade", "Status");
        cetakGaris();
    }

    static void cetakBaris(int indeks, int nomor) {
        String namaTampil = DataMahasiswa.nama[indeks].length() > 20
                ? DataMahasiswa.nama[indeks].substring(0, 20)
                : DataMahasiswa.nama[indeks];
        System.out.printf("| %-3d | %-10s | %-20s | %5.1f | %5.1f | %5.1f | %6.2f | %-5c | %-11s |%n",
                nomor,
                DataMahasiswa.nim[indeks],
                namaTampil,
                DataMahasiswa.tugas[indeks],
                DataMahasiswa.uts[indeks],
                DataMahasiswa.uas[indeks],
                DataMahasiswa.akhir[indeks],
                DataMahasiswa.grade[indeks],
                DataMahasiswa.tentukanStatus(DataMahasiswa.akhir[indeks]));
    }

    static void tampilkanLaporan() {
        System.out.println("\n========== LAPORAN REKAPITULASI NILAI ==========");
        if (DataMahasiswa.jumlah == 0) {
            System.out.println("Belum ada data.");
            return;
        }

        double total = 0;
        int indeksMax = 0;
        int indeksMin = 0;
        int lulus = 0;
        int[] sebaranGrade = new int[5];

        for (int i = 0; i < DataMahasiswa.jumlah; i++) {
            total += DataMahasiswa.akhir[i];
            if (DataMahasiswa.akhir[i] > DataMahasiswa.akhir[indeksMax]) indeksMax = i;
            if (DataMahasiswa.akhir[i] < DataMahasiswa.akhir[indeksMin]) indeksMin = i;
            if (DataMahasiswa.akhir[i] >= DataMahasiswa.BATAS_LULUS) lulus++;

            switch (DataMahasiswa.grade[i]) {
                case 'A': sebaranGrade[0]++; break;
                case 'B': sebaranGrade[1]++; break;
                case 'C': sebaranGrade[2]++; break;
                case 'D': sebaranGrade[3]++; break;
                default: sebaranGrade[4]++;
            }
        }

        double rata = total / DataMahasiswa.jumlah;
        double persenLulus = (lulus * 100.0) / DataMahasiswa.jumlah;

        System.out.println("Jumlah mahasiswa     : " + DataMahasiswa.jumlah);
        System.out.printf("Rata-rata nilai akhir: %.2f%n", rata);
        System.out.printf("Nilai tertinggi      : %.2f (%s - %s)%n",
                DataMahasiswa.akhir[indeksMax], DataMahasiswa.nama[indeksMax], DataMahasiswa.nim[indeksMax]);
        System.out.printf("Nilai terendah       : %.2f (%s - %s)%n",
                DataMahasiswa.akhir[indeksMin], DataMahasiswa.nama[indeksMin], DataMahasiswa.nim[indeksMin]);
        System.out.printf("Lulus / Tidak lulus  : %d / %d (%.1f%% lulus)%n",
                lulus, DataMahasiswa.jumlah - lulus, persenLulus);

        System.out.println("\nSebaran grade:");
        String huruf = "ABCDE";
        for (int g = 0; g < 5; g++) {
            System.out.printf(" %c : %-3d ", huruf.charAt(g), sebaranGrade[g]);
            for (int k = 0; k < sebaranGrade[g]; k++) {
                System.out.print("#");
            }
            System.out.println();
        }

        System.out.println("\nMahasiswa di atas rata-rata kelas:");
        int diAtas = 0;
        for (int i = 0; i < DataMahasiswa.jumlah; i++) {
            if (DataMahasiswa.akhir[i] > rata) {
                System.out.printf(" - %s (%.2f)%n", DataMahasiswa.nama[i], DataMahasiswa.akhir[i]);
                diAtas++;
            }
        }
        if (diAtas == 0) {
            System.out.println(" (tidak ada)");
        }

        System.out.println("\nMahasiswa yang perlu remedial (tidak lulus):");
        int remedial = 0;
        for (int i = 0; i < DataMahasiswa.jumlah; i++) {
            if (DataMahasiswa.akhir[i] < DataMahasiswa.BATAS_LULUS) {
                System.out.printf(" - %s (%.2f)%n", DataMahasiswa.nama[i], DataMahasiswa.akhir[i]);
                remedial++;
            }
        }
        if (remedial == 0) {
            System.out.println(" (tidak ada)");
        }
        System.out.println("================================================");
    }
}
