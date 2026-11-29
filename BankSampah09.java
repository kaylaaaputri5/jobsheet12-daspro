import java.util.Scanner;
public class BankSampah09 {

    static Scanner sc = new Scanner(System.in);

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Berat setoran sampah nasabah ke- " + (i + 1) + "(Kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }
    static void tampilSetoran(double[] setoran) {
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke- " + (i + 1) + ": " + setoran[i] + "Kg");
        }
    }
    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }
        return total;
    }
    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }
    static int nasabahTerbanyak(double[] setoran) {
        int indeks = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeks]) {
                indeks = i;
            }
        }
        return indeks;
    }
    public static void main(String[] args) {
        System.out.println("Masukkan jumlah nasabah: ");
        int n = sc.nextInt();

        double[] setoran = inputSetoran(n);
        System.out.println("\n====== SETORAN ======");
        tampilSetoran(setoran);

        System.out.println("\n===== SALDO NASABAH (Rp3000/Kg) =====");
        for (int i = 0; i < n; i++) {
            double saldo = hitungSaldo(setoran[i], 3000);
            System.out.println("Nasabah ke-" + (i + 1) + ": Rp" + saldo);
        }
        System.out.println("\nTotal setoran seluruh nasabah: " + totalSetoran(setoran) + "Kg");
        int idx = nasabahTerbanyak(setoran);
        System.out.println("Nasabah terbanyak: nasabah ke-" + (idx + 1) + "(" + setoran[idx] + "Kg)");

        sc.close();
    }
}