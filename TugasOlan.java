
import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int saldo = 100000;  // saldo awal
        int simpan, ambil;
        int pilihan;

        System.out.println("Menu ATM");
        System.out.println("1. Cek Saldo");
        System.out.println("2. Simpan Uang");
        System.out.println("3. Ambil Uang");
        System.out.print("Pilih Menu: ");
        pilihan = input.nextInt();

        switch (pilihan) {
            case 1:
                System.out.println("Saldo anda adalah Rp: " + saldo);
                break;
            case 2:
                System.out.print("Jumlah uang yang anda simpan Rp: ");
                simpan = input.nextInt();
                saldo += simpan;
                System.out.println("Saldo anda adalah Rp: " + saldo);
                break;
            case 3:
                System.out.print("Jumlah uang yang anda ambil Rp: ");
                ambil = input.nextInt();
                if (ambil > saldo) {
                    System.out.println("Saldo tidak cukup!");
                } else {
                    saldo -= ambil;
                    System.out.println("Saldo anda adalah Rp: " + saldo);
                }
                break;
            default:
                System.out.println("Menu tidak tersedia.");
        }

        input.close();
    }
}
