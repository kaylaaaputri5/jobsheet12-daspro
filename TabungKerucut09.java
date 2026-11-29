import java.util.Scanner;
public class TabungKerucut09 {

    static double luasLingkaran(double r) {
        return Math.PI * r * r;
    }
    static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;
    }
    static double luasPermukaanTabung(double r, double t) {
        return 2 * Math.PI * r * (r + t);
    }
    static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== HITUNG BANGUN RUANG =====");
            System.out.println("1. Luas Lingkaran");
            System.out.println("2. Volume Tabung");
            System.out.println("3. Luas Permukaan Tabung");
            System.out.println("4. Volume Kerucut");
            System.out.println("0. Keluar");
            System.out.println("Pilih menu: ");
            int pilihan = sc.nextInt();

            if (pilihan == 0) {
                break;
            }
            if (pilihan < 1 || pilihan > 4) {
                System.out.println("Pilihan tidak valid.");
                continue;
            }

            System.out.print("Jari - jari: ");
            double r = sc.nextDouble();
            double t = 0;

            if (pilihan > 1) {
                System.out.print("Tinggi: ");
                t = sc.nextDouble();
            }

            System.out.println("\n===== MENAMPILKAN HASIL =====");

            if (pilihan == 1) {
                System.out.println("Luas Lingkaran = " + luasLingkaran(r));
            } else if (pilihan == 2) {
                System.out.println("Volume Tabung = " + volumeTabung(r, t));
            } else if (pilihan == 3) {
                System.out.println("Luas Permukaan Tabung = " + luasPermukaanTabung(r, t));
            } else {
                System.out.println("Volume Kerucut = " + volumeKerucut(r, t));
            }
        }
        sc.close();
    }
}