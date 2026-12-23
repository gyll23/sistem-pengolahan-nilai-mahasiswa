final class DataMahasiswa {

    static final int MAKS = 100;
    static final double BOBOT_TUGAS = 0.30;
    static final double BOBOT_UTS = 0.30;
    static final double BOBOT_UAS = 0.40;
    static final double BATAS_LULUS = 55.0;

    static final String[] nim = new String[MAKS];
    static final String[] nama = new String[MAKS];
    static final double[] tugas = new double[MAKS];
    static final double[] uts = new double[MAKS];
    static final double[] uas = new double[MAKS];
    static final double[] akhir = new double[MAKS];
    static final char[] grade = new char[MAKS];
    static int jumlah;

    private DataMahasiswa() {
    }

    static double hitungNilaiAkhir(double nilaiTugas, double nilaiUts, double nilaiUas) {
        return (nilaiTugas * BOBOT_TUGAS)
                + (nilaiUts * BOBOT_UTS)
                + (nilaiUas * BOBOT_UAS);
    }

    static char tentukanGrade(double nilai) {
        if (nilai >= 85) return 'A';
        else if (nilai >= 70) return 'B';
        else if (nilai >= 55) return 'C';
        else if (nilai >= 40) return 'D';
        else return 'E';
    }

    static String tentukanStatus(double nilai) {
        return nilai >= BATAS_LULUS ? "LULUS" : "TIDAK LULUS";
    }

    static void hitungUlang(int indeks) {
        akhir[indeks] = hitungNilaiAkhir(tugas[indeks], uts[indeks], uas[indeks]);
        grade[indeks] = tentukanGrade(akhir[indeks]);
    }

    static int cariIndexNim(String target) {
        for (int i = 0; i < jumlah; i++) {
            if (nim[i].equals(target)) {
                return i;
            }
        }
        return -1;
    }

    static int binarySearchNim(String target) {
        int kiri = 0;
        int kanan = jumlah - 1;
        while (kiri <= kanan) {
            int tengah = (kiri + kanan) / 2;
            int banding = nim[tengah].compareTo(target);
            if (banding == 0) {
                return tengah;
            } else if (banding < 0) {
                kiri = tengah + 1;
            } else {
                kanan = tengah - 1;
            }
        }
        return -1;
    }

    static void bubbleSortNilai(boolean naik) {
        for (int i = 0; i < jumlah - 1; i++) {
            boolean tukar = false;
            for (int j = 0; j < jumlah - 1 - i; j++) {
                boolean harusTukar = naik ? akhir[j] > akhir[j + 1]
                        : akhir[j] < akhir[j + 1];
                if (harusTukar) {
                    tukarData(j, j + 1);
                    tukar = true;
                }
            }
            if (!tukar) {
                break;
            }
        }
    }

    static void selectionSortNama() {
        for (int i = 0; i < jumlah - 1; i++) {
            int min = i;
            for (int j = i + 1; j < jumlah; j++) {
                if (nama[j].compareToIgnoreCase(nama[min]) < 0) {
                    min = j;
                }
            }
            if (min != i) {
                tukarData(i, min);
            }
        }
    }

    static void urutkanNim() {
        for (int i = 0; i < jumlah - 1; i++) {
            int min = i;
            for (int j = i + 1; j < jumlah; j++) {
                if (nim[j].compareTo(nim[min]) < 0) {
                    min = j;
                }
            }
            if (min != i) {
                tukarData(i, min);
            }
        }
    }

    static void tambahDataContoh() {
        String[] daftarNim = {
            "G1A026103", "G1A026047", "G1A026045",
            "G1A026059", "G1A026117", "G1A026057"
        };
        String[] daftarNama = {
            "Rio Akram", "Viola Salsabila", "Filiyah Titi Vanila",
            "Chelsea Dega Putri", "Calysta Khanaya Putri", "Agylion Maulana"
        };
        double[][] nilai = {
            {80, 75, 85}, {90, 88, 92}, {60, 50, 55},
            {70, 72, 68}, {40, 35, 30}, {85, 80, 90}
        };

        int ditambah = 0;
        for (int i = 0; i < daftarNim.length; i++) {
            if (jumlah < MAKS && cariIndexNim(daftarNim[i]) == -1) {
                nim[jumlah] = daftarNim[i];
                nama[jumlah] = daftarNama[i];
                tugas[jumlah] = nilai[i][0];
                uts[jumlah] = nilai[i][1];
                uas[jumlah] = nilai[i][2];
                hitungUlang(jumlah);
                jumlah++;
                ditambah++;
            }
        }
        System.out.println(ditambah + " data contoh ditambahkan.");
    }

    static void hapusData(int indeks) {
        for (int i = indeks; i < jumlah - 1; i++) {
            salin(i + 1, i);
        }
        jumlah--;
    }

    private static void salin(int asal, int tujuan) {
        nim[tujuan] = nim[asal];
        nama[tujuan] = nama[asal];
        tugas[tujuan] = tugas[asal];
        uts[tujuan] = uts[asal];
        uas[tujuan] = uas[asal];
        akhir[tujuan] = akhir[asal];
        grade[tujuan] = grade[asal];
    }

    private static void tukarData(int a, int b) {
        String tempNim = nim[a];
        nim[a] = nim[b];
        nim[b] = tempNim;

        String tempNama = nama[a];
        nama[a] = nama[b];
        nama[b] = tempNama;

        double tempTugas = tugas[a];
        tugas[a] = tugas[b];
        tugas[b] = tempTugas;

        double tempUts = uts[a];
        uts[a] = uts[b];
        uts[b] = tempUts;

        double tempUas = uas[a];
        uas[a] = uas[b];
        uas[b] = tempUas;

        double tempAkhir = akhir[a];
        akhir[a] = akhir[b];
        akhir[b] = tempAkhir;

        char tempGrade = grade[a];
        grade[a] = grade[b];
        grade[b] = tempGrade;
    }
}
