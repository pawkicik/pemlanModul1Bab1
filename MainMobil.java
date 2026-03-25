// Modul 1 Bab 1

import java.util.Scanner;

public class MainMobil {
  public static void main (String[] args) {
    Scanner sc = new Scanner(System.in);
    Mobil m1 = new Mobil();

    System.out.println("Masukkan merk mobil: ");
    String merk = sc.nextLine();
    m1.setManufaktur(merk);
   
    System.out.println("Masukkan nomor plat: ");
    String noPlat = sc.nextLine();
    m1.setNoPlat(noPlat);

    System.out.println("MAsukkan warna mobil: ");
    String warna = sc.nextLine();
    m1.setWarna(warna);

    System.out.println("Masukkan kecepatan mobil: ");
    int kecepatan = sc.nextInt();
    m1.setKecepatan(kecepatan);

    System.out.println("Informasi berhasil disimpan");
    m1.displayMessage();

    sc.close();
  }
}
