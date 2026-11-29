public class HitungBalok09 {

    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    public static void main(String[] args) {
        System.out.println("Balok 1");
        System.out.println("Luas Permukaan: " + hitungLuasPermukaanBalok(4, 3, 5));
        System.out.println("Volume        : " + hitungVolume(5, 4, 3));

        System.out.println("\nBalok 2");
        System.out.println("Luas permukaan: " + hitungLuasPermukaanBalok(6, 2, 7));
        System.out.println("Volume        : " + hitungVolume(7, 6, 2));

        System.out.println("\nBalok 3");
        System.out.println("Luas permukaan: " + hitungLuasPermukaanBalok(10, 8, 3));
        System.out.println("Volume        : " + hitungVolume(3, 10, 8));
    }
}