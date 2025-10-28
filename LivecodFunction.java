import java.util.Scanner;

public class LivecodFunction {
    static int hitungLuas(int s) {
        return s*s;
    }
    static int hitungLuas(int p, int l) {
        return p*l;
    }
    static double LuasSegitiga(double a, double t) {
        return 0.5*a*t;
    }
    static double LuasLingkaran(double r) {
        return 3.14*r*r;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean ulang = true;

        while (ulang) {
            System.out.println("Ingin Menghitung Luas Apa??");
            System.out.println("1. Persegi");
            System.out.println("2. Persegi Panjang");
            System.out.println("3. Segitiga");
            System.out.println("4. Lingkaran");
            System.out.print("Masukkan Pilihan Kamu: ");
            int pilihan = input.nextInt();

            double hasil = 0;

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan sisi: ");
                    int s = input.nextInt();
                    hasil = hitungLuas(s);
                    System.out.println("Luas Persegi: " + hasil);
                    break;
                case 2:
                    System.out.print("Masukkan panjang: ");
                    int p = input.nextInt();
                    System.out.print("Masukkan lebar: ");
                    int l = input.nextInt();
                    hasil = hitungLuas(p,l);
                    System.out.println("Luas Persegi Panjang: " + hasil);
                    break;
                case 3:
                    System.out.print("Masukkan alas: ");
                    double a = input.nextDouble();
                    System.out.print("Masukkan tinggi: ");
                    double t = input.nextDouble();
                    hasil = LuasSegitiga(a,t);
                    System.out.println("Luas Segitiga: " + hasil);
                    break;
                case 4:
                    System.out.print("Masukkan jari-jari: ");
                    double r = input.nextDouble();
                    hasil = LuasLingkaran(r);
                    System.out.println("Luas Lingkaran: " + hasil);
                    break;
                default:
                    System.out.println("Pilihan kamu tidak valid");
            }

            System.out.println("Apakah kamu mau menghitung lagi? : ");
            System.out.println("1. Iya ");
            System.out.println("2. Tidak");

            int jawab = input.nextInt();
            if (jawab == 2 ) {
                ulang = false;
                System.out.println("Program selesai. Terima kasih ya!");
            }
        }
        input.close();
    }
}
