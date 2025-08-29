import java.util.Scanner;

public class KalkulatorSederhana {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        double angka1 = sc.nextDouble();

        System.out.print("Masukkan operator (+, -, *, /): ");
        String op = sc.next();

        System.out.print("Masukkan angka kedua: ");
        double angka2 = sc.nextDouble();

        double hasil;

        if (op.equals("+")) {
            hasil = angka1 + angka2;
        } else if (op.equals("-")) {
            hasil = angka1 - angka2;
        } else if (op.equals("*")) {
            hasil = angka1 * angka2;
        } else if (op.equals("/")) {
            if (angka2 == 0) {
                System.out.println("Error: Tidak bisa dibagi nol.");
                return;
            } else {
                hasil = angka1 / angka2;
            }
        } else {
            System.out.println("Operator tidak valid.");
            return;
        }


        if (hasil % 1 == 0) {
            System.out.println("Hasil: " + (int) hasil);
        } else {
            System.out.println("Hasil: " + hasil);
        }
    }
}
