public class Main {

    static int tambah(int a, int b) {
        return a + b;
    }

    static int kurang(int a, int b) {
        return a - b;
    }

    static int kali(int a, int b) {
        return a * b;
    }

    static double bagi(int a, int b) {
        return (double) a / b;
    }

    public static void main(String[] args) {

        int hasilTambah = tambah(10, 5);
        int hasilKurang = kurang(10, 5);
        int hasilKali = kali(10, 5);
        double hasilBagi = bagi(10, 5);

        System.out.println("tambah: " + hasilTambah);
        System.out.println("kurang: " + hasilKurang);
        System.out.println("kali: " + hasilKali);
        System.out.println("bagi: " + hasilBagi);
    }
  }
