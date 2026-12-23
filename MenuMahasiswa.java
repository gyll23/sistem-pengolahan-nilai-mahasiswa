final class MenuMahasiswa {

    private MenuMahasiswa() {
    }

    static void jalankan() {
        boolean jalan = true;
        while (jalan) {
            tampilkanMenu();
            int pilih = InputMahasiswa.bacaInt("Pilih menu", 0, 9);

            switch (pilih) {
                case 1 -> tambahData();
                case 2 -> TampilanMahasiswa.tampilkanData();
                case 3 -> ubahData();
                case 4 -> hapusData();
                case 5 -> menuCari();
                case 6 -> menuUrut();
                case 7 -> TampilanMahasiswa.tampilkanLaporan();
                case 8 -> PenyimpananCSV.simpanKeCSV();
                case 9 -> DataMahasiswa.tambahDataContoh();
                case 0 -> {
                    PenyimpananCSV.simpanKeCSV();
                    System.out.println("\nTerima kasih. Program selesai.");
                    jalan = false;
                }
                default -> System.out.println("Menu tidak tersedia.");
            }
        }
    }

    private static void tampilkanMenu() {
        System.out.println("\n==========================================");
        System.out.println("   SISTEM PENGOLAHAN NILAI MAHASISWA");
        System.out.println("   Program Studi Informatika");
        System.out.println("==========================================");
        System.out.println(" 1. Tambah data mahasiswa");
        System.out.println(" 2. Tampilkan data mahasiswa");
        System.out.println(" 3. Ubah data mahasiswa");
        System.out.println(" 4. Hapus data mahasiswa");
        System.out.println(" 5. Cari data mahasiswa");
        System.out.println(" 6. Urutkan data mahasiswa");
        System.out.println(" 7. Laporan / rekapitulasi nilai");
        System.out.println(" 8. Simpan data ke file CSV");
        System.out.println(" 9. Isi data contoh (untuk demo)");
        System.out.println(" 0. Keluar");
        System.out.println("------------------------------------------");
        System.out.println(" Jumlah data saat ini: " + DataMahasiswa.jumlah + " / " + DataMahasiswa.MAKS);
    }

    private static void tambahData() {
        System.out.println("\n--- TAMBAH DATA MAHASISWA ---");
        if (DataMahasiswa.jumlah >= DataMahasiswa.MAKS) {
            System.out.println("Data penuh! Hapus data terlebih dahulu.");
            return;
        }

        String nim = InputMahasiswa.bacaNimFormat("NIM");
        if (DataMahasiswa.cariIndexNim(nim) != -1) {
            System.out.println("  ! NIM sudah terdaftar. Data tidak ditambahkan.");
            return;
        }

        int indeks = DataMahasiswa.jumlah;
        DataMahasiswa.nim[indeks] = nim;
        DataMahasiswa.nama[indeks] = InputMahasiswa.bacaTeks("Nama");
        DataMahasiswa.tugas[indeks] = InputMahasiswa.bacaNilai("Nilai Tugas");
        DataMahasiswa.uts[indeks] = InputMahasiswa.bacaNilai("Nilai UTS");
        DataMahasiswa.uas[indeks] = InputMahasiswa.bacaNilai("Nilai UAS");
        DataMahasiswa.hitungUlang(indeks);
        DataMahasiswa.jumlah++;

        System.out.println("Data berhasil ditambahkan.");
    }

    private static void ubahData() {
        System.out.println("\n--- UBAH DATA MAHASISWA ---");
        if (DataMahasiswa.jumlah == 0) {
            System.out.println("Belum ada data.");
            return;
        }
        int indeks = DataMahasiswa.cariIndexNim(
                InputMahasiswa.bacaNimFormat("Masukkan NIM yang akan diubah"));
        if (indeks == -1) {
            System.out.println("  ! NIM tidak ditemukan.");
            return;
        }

        System.out.println("Data saat ini:");
        TampilanMahasiswa.cetakHeader();
        TampilanMahasiswa.cetakBaris(indeks, 1);
        TampilanMahasiswa.cetakGaris();

        System.out.println("Pilih bagian yang diubah:");
        System.out.println(" 1. Nama\n 2. Nilai Tugas\n 3. Nilai UTS\n 4. Nilai UAS\n 5. Semua nilai");
        int pilihan = InputMahasiswa.bacaInt("Pilihan", 1, 5);

        switch (pilihan) {
            case 1 -> DataMahasiswa.nama[indeks] = InputMahasiswa.bacaTeks("Nama baru");
            case 2 -> DataMahasiswa.tugas[indeks] = InputMahasiswa.bacaNilai("Nilai Tugas baru");
            case 3 -> DataMahasiswa.uts[indeks] = InputMahasiswa.bacaNilai("Nilai UTS baru");
            case 4 -> DataMahasiswa.uas[indeks] = InputMahasiswa.bacaNilai("Nilai UAS baru");
            case 5 -> {
                DataMahasiswa.tugas[indeks] = InputMahasiswa.bacaNilai("Nilai Tugas baru");
                DataMahasiswa.uts[indeks] = InputMahasiswa.bacaNilai("Nilai UTS baru");
                DataMahasiswa.uas[indeks] = InputMahasiswa.bacaNilai("Nilai UAS baru");
            }
            default -> {
            }
        }
        DataMahasiswa.hitungUlang(indeks);
        System.out.println("Data berhasil diubah.");
    }

    private static void hapusData() {
        System.out.println("\n--- HAPUS DATA MAHASISWA ---");
        if (DataMahasiswa.jumlah == 0) {
            System.out.println("Belum ada data.");
            return;
        }
        int indeks = DataMahasiswa.cariIndexNim(
                InputMahasiswa.bacaNimFormat("Masukkan NIM yang akan dihapus"));
        if (indeks == -1) {
            System.out.println("  ! NIM tidak ditemukan.");
            return;
        }

        System.out.print("Yakin menghapus " + DataMahasiswa.nama[indeks] + "? (y/n): ");
        String yakin = InputMahasiswa.bacaBaris();
        if (yakin.equalsIgnoreCase("y")) {
            DataMahasiswa.hapusData(indeks);
            System.out.println("Data berhasil dihapus.");
        } else {
            System.out.println("Penghapusan dibatalkan.");
        }
    }

    private static void menuCari() {
        System.out.println("\n--- CARI DATA MAHASISWA ---");
        if (DataMahasiswa.jumlah == 0) {
            System.out.println("Belum ada data.");
            return;
        }
        System.out.println(" 1. Cari berdasarkan NIM (Linear Search)");
        System.out.println(" 2. Cari berdasarkan NIM (Binary Search, data diurutkan dulu)");
        System.out.println(" 3. Cari berdasarkan nama (pencarian sebagian kata)");
        int pilihan = InputMahasiswa.bacaInt("Pilihan", 1, 3);

        switch (pilihan) {
            case 1 -> {
                int indeks = DataMahasiswa.cariIndexNim(InputMahasiswa.bacaNimFormat("NIM"));
                tampilkanHasilTunggal(indeks);
            }
            case 2 -> {
                DataMahasiswa.urutkanNim();
                System.out.println("(Data telah diurutkan berdasarkan NIM)");
                int indeks = DataMahasiswa.binarySearchNim(InputMahasiswa.bacaNimFormat("NIM"));
                tampilkanHasilTunggal(indeks);
            }
            default -> cariNama();
        }
    }

    private static void cariNama() {
        String kunci = InputMahasiswa.bacaTeks("Kata kunci nama").toLowerCase();
        int ditemukan = 0;
        for (int i = 0; i < DataMahasiswa.jumlah; i++) {
            if (DataMahasiswa.nama[i].toLowerCase().contains(kunci)) {
                if (ditemukan == 0) {
                    TampilanMahasiswa.cetakHeader();
                }
                ditemukan++;
                TampilanMahasiswa.cetakBaris(i, ditemukan);
            }
        }
        if (ditemukan == 0) {
            System.out.println("  ! Tidak ada nama yang mengandung \"" + kunci + "\".");
        } else {
            TampilanMahasiswa.cetakGaris();
            System.out.println(ditemukan + " data ditemukan.");
        }
    }

    private static void tampilkanHasilTunggal(int indeks) {
        if (indeks == -1) {
            System.out.println("  ! Data tidak ditemukan.");
        } else {
            TampilanMahasiswa.cetakHeader();
            TampilanMahasiswa.cetakBaris(indeks, 1);
            TampilanMahasiswa.cetakGaris();
        }
    }

    private static void menuUrut() {
        System.out.println("\n--- URUTKAN DATA MAHASISWA ---");
        if (DataMahasiswa.jumlah < 2) {
            System.out.println("Data kurang dari 2, tidak perlu diurutkan.");
            return;
        }
        System.out.println(" 1. Nilai akhir tertinggi ke terendah (Bubble Sort)");
        System.out.println(" 2. Nilai akhir terendah ke tertinggi (Bubble Sort)");
        System.out.println(" 3. Nama A-Z (Selection Sort)");
        System.out.println(" 4. NIM terkecil ke terbesar (Selection Sort)");
        int pilihan = InputMahasiswa.bacaInt("Pilihan", 1, 4);

        switch (pilihan) {
            case 1 -> DataMahasiswa.bubbleSortNilai(false);
            case 2 -> DataMahasiswa.bubbleSortNilai(true);
            case 3 -> DataMahasiswa.selectionSortNama();
            case 4 -> DataMahasiswa.urutkanNim();
            default -> {
            }
        }
        System.out.println("Data berhasil diurutkan.");
        TampilanMahasiswa.tampilkanData();
    }

}
