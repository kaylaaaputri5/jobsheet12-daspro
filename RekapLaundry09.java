// Rekap Laundry dinamis
import java.util.Scanner;
public class RekapLaundry09 {
    
    static Scanner sc = new Scanner(System.in);
    static void inputData(int[][] data, String[] layanan) {
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                System.out.print(layanan[i] + " Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }
    static void tampilData(int[][] data, String[] layanan, int[] harga) {
        System.out.print("\nLayanan\tHarga/kg");
        for (int j = 0; j < data[0].length; j++) {
            System.out.print("\tHari ke-" + (j + 1));
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.print(layanan[i] + "\t" + harga[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("\t" + data[i][j]);
            }
            System.out.println();
        }
    }


    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }


    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idx = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idx)) {
                idx = i;
            }
        }
        System.out.println("Layanan tertinggi: " + layanan[idx] + " (" + totalPerLayanan(data, idx) + " kg)");
    }


    static int hariTersibuk(int[][] data) {
        int idxMax = 0;
        int totalMax = 0;
        for (int j = 0; j < data[0].length; j++) {
            int total = 0;
            for (int i = 0; i < data.length; i++) {
                total += data[i][j];
            }
            if (total > totalMax) {
                totalMax = total;
                idxMax = j;
            }
        }
        return idxMax;
    }


    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        int totalSemua = 0;
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            System.out.println("Pendapatan " + layanan[i] + ": Rp" + pendapatan);
            totalSemua += pendapatan;
        }
        System.out.println("Total pendapatan: Rp" + totalSemua);
    }


    public static void main(String[] args) {
        System.out.print("Jumlah layanan: ");
        int jmlLayanan = sc.nextInt();
        System.out.print("Jumlah hari: ");
        int jmlHari = sc.nextInt();


        String[] layanan = new String[jmlLayanan];
        int[] harga = new int[jmlLayanan];
        int[][] data = new int[jmlLayanan][jmlHari];


        sc.nextLine(); 
        for (int i = 0; i < jmlLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg: ");
            harga[i] = sc.nextInt();
            sc.nextLine(); 
        }


        inputData(data, layanan);
        tampilData(data, layanan, harga);


        System.out.println();
        for (int i = 0; i < jmlLayanan; i++) {
            System.out.println("Total " + layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }
        tampilLayananTertinggi(data, layanan);
        System.out.println("Hari tersibuk: Hari ke-" + (hariTersibuk(data) + 1));
        tampilPendapatan(data, layanan, harga);

        sc.close();
    }
}
