import java.util.InputMismatchException;
import java.util.Scanner;

public class KostBeraksi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Masukkan jumlah penghuni: ");
            int jumlah = scanner.nextInt();
            scanner.nextLine();

            if (jumlah <= 0) {
                throw new IllegalArgumentException("Jumlah penghuni harus lebih dari 0");
            }

            PenghuniDetail[] penghuniList = new PenghuniDetail[jumlah];

            for (int i = 0; i < jumlah; i++) {
                System.out.println("\n--- Data Penghuni ke-" + (i + 1) + " ---");

                System.out.print("Nama: ");
                String nama = scanner.nextLine();

                System.out.print("No. KTP: ");
                String noKTP = scanner.nextLine();

                System.out.print("No. Kamar (contoh A1/B2/C3): ");
                String noKamar = scanner.nextLine();

                System.out.print("Lama Sewa (bulan): ");
                int lamaSewa = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Hari Telat Bayar (0 jika tidak telat): ");
                int hariTelat = scanner.nextInt();
                scanner.nextLine();

                penghuniList[i] = new PenghuniDetail(nama, noKTP, noKamar, lamaSewa, hariTelat);
            }

            System.out.println("\n=== DAFTAR TAGIHAN PENGHUNI KOST ===");
            for (PenghuniDetail p : penghuniList) {
                System.out.println("--------------------------------------");
                System.out.println(p.displayInfo());
            }
            System.out.println("--------------------------------------");

            System.out.println("\n(Contoh overloading dengan diskon 10% untuk penghuni pertama)");
            System.out.println(penghuniList[0].displayInfo("Pelanggan lama - diskon 10%"));
            System.out.println("Tagihan dengan diskon: Rp" + penghuniList[0].hitungTagihan(10));

        } catch (InputMismatchException e) {
            System.out.println("Error: Input harus berupa angka yang valid.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}