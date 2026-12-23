import java.util.Scanner;

final class InputMahasiswa {

    private static final Scanner SCANNER = new Scanner(System.in);

    private InputMahasiswa() {
    }

    static int bacaInt(String pesan, int min, int max) {
        while (true) {
            System.out.print(pesan + " (" + min + "-" + max + "): ");
            String teks = SCANNER.nextLine().trim();
            try {
                int nilai = Integer.parseInt(teks);
                if (nilai >= min && nilai <= max) {
                    return nilai;
                }
                System.out.println("  ! Angka harus antara " + min + " dan " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("  ! Input harus berupa bilangan bulat.");
            }
        }
    }

    static double bacaNilai(String pesan) {
        while (true) {
            System.out.print(pesan + " (0-100): ");
            String teks = SCANNER.nextLine().trim().replace(',', '.');
            try {
                double nilai = Double.parseDouble(teks);
                if (nilai >= 0 && nilai <= 100) {
                    return nilai;
                }
                System.out.println("  ! Nilai harus antara 0 dan 100.");
            } catch (NumberFormatException e) {
                System.out.println("  ! Input harus berupa angka.");
            }
        }
    }

    static String bacaTeks(String pesan) {
        while (true) {
            System.out.print(pesan + ": ");
            String teks = SCANNER.nextLine().trim();
            if (!teks.isEmpty()) {
                return teks;
            }
            System.out.println("  ! Input tidak boleh kosong.");
        }
    }

    static String bacaNimFormat(String pesan) {
        while (true) {
            String teks = bacaTeks(pesan);
            boolean hurufAtauAngka = true;
            for (int i = 0; i < teks.length(); i++) {
                char karakter = teks.charAt(i);
                if (!Character.isLetterOrDigit(karakter)) {
                    hurufAtauAngka = false;
                    break;
                }
            }
            if (hurufAtauAngka && teks.length() >= 5 && teks.length() <= 12) {
                return teks.toUpperCase();
            }
            System.out.println("  ! NIM harus 5-12 karakter dan hanya boleh huruf/angka.");
        }
    }

    static String bacaBaris() {
        return SCANNER.nextLine().trim();
    }
}
