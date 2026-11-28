import java.util.Scanner;

public class Main {

    static void perkenalan() {

        Scanner in = new Scanner(System.in);

        System.out.print("nama: ");
        String nama = in.nextLine();

        System.out.print("prodi: ");
        String prodi = in.nextLine();

        System.out.println("kenalkan saya " + nama +
                " dari prodi " + prodi);
    }

    public static void main(String[] args) {

        perkenalan();

    }
}
