import java.io.*;
import java.util.Scanner;

public class Main {
  private static Menu menu = new Menu();
  private static Scanner sc = new Scanner(System.in);

  public static void main(String[] args) {
      loadMenuDariFile();
      int pilihan;
      do {
          System.out.println("\n=== MANAJEMEN RESTAURAN ===");
          System.out.println("1. Tambah Item Menu");
          System.out.println("2. Tampilkan Menu");
          System.out.println("3. Buat Pesanan Baru");
          System.out.println("4. Keluar");
          System.out.print("Pilih menu: ");
          pilihan = sc.nextInt();
          sc.nextLine();

          switch (pilihan) {
              case 1 -> tambahItemMenu();
              case 2 -> menu.tampilkanMenu();
              case 3 -> prosesPesanan();
              case 4 -> {
                  System.out.println("Sampai jumpa!");
                  simpanMenuKeFile();
              }
              default -> System.out.println("Pilihan tidak valid!");
          }
      } while (pilihan != 4);
  }

  private static void tambahItemMenu() {
    System.out.println("\nJenis item: 1. Makanan  2. Minuman  3. Diskon");
    System.out.print("Pilih: ");
    int jenis = sc.nextInt();
    sc.nextLine();

    System.out.print("Nama: ");
    String nama = sc.nextLine();

    if (jenis == 3) {
        System.out.print("Persen diskon (contoh: 20): ");
        double diskon = sc.nextDouble();
        menu.tambahItem(new Diskon(nama, diskon));
    } else {
        System.out.print("Harga: ");
        double harga = sc.nextDouble();
        sc.nextLine();

        if (jenis == 1) {
            System.out.print("Jenis makanan (Berat/Camilan/Dessert): ");
            String jenisMkn = sc.nextLine();
            menu.tambahItem(new Makanan(nama, harga, jenisMkn));
        } else if (jenis == 2) {
            System.out.print("Jenis minuman (Panas/Dingin): ");
            String jenisMnm = sc.nextLine();
            menu.tambahItem(new Minuman(nama, harga, jenisMnm));
        }
    }
    System.out.println("Item berhasil ditambahkan!");
    simpanMenuKeFile();
  }

  private static void prosesPesanan() {
    Pesanan pesanan = new Pesanan();
    menu.tampilkanMenu();

    while (true) {
        System.out.print("\nMasukkan nama menu (atau 'selesai' untuk bayar): ");
        String input = sc.nextLine();

        if (input.equalsIgnoreCase("selesai")) break;

        MenuItem item = menu.cariItem(input);
        if (item == null) {
            System.out.println("Item tidak ditemukan!");
        } else {
            pesanan.tambahItem(item);
            System.out.println(item.getNama() + " ditambahkan ke pesanan.");
        }
    }

    pesanan.tampilkanStruk();

    simpanStrukKeFile(pesanan);
  }

  private static void simpanMenuKeFile() {
    try (PrintWriter pw = new PrintWriter(new FileWriter("menu.txt"))) {
      for (MenuItem item : menu.getDaftarMenu()) {
        if (item instanceof Makanan m) {
            pw.println("Makanan|" + m.getNama() + "|" + m.getHarga());
        } else if (item instanceof Minuman m) {
            pw.println("Minuman|" + m.getNama() + "|" + m.getHarga());
        } else if (item instanceof Diskon d) {
            pw.println("Diskon|" + item.getNama().replace(" (Diskon)", "") + "|" + d.getPersenDiskon());
        }
      }
    } catch (IOException e) {
      System.out.println("Gagal menyimpan menu: " + e.getMessage());
    }
  }

  private static void loadMenuDariFile() {
    File file = new File("menu.txt");
    if (!file.exists()) return;

    try (BufferedReader br = new BufferedReader(new FileReader(file))) {
      String line;
      while ((line = br.readLine()) != null) {
        String[] parts = line.split("\\|");
        switch (parts[0]) {
            case "Makanan" -> menu.tambahItem(new Makanan(parts[1], Double.parseDouble(parts[2]), parts.length > 3 ? parts[3] : "Umum"));
            case "Minuman" -> menu.tambahItem(new Minuman(parts[1], Double.parseDouble(parts[2]), "Dingin"));
            case "Diskon" -> menu.tambahItem(new Diskon(parts[1], Double.parseDouble(parts[2])));
        }
      }
    } catch (Exception e) {
      System.out.println("Gagal load menu, mulai dari kosong.");
    }
  }

  private static void simpanStrukKeFile(Pesanan pesanan) {
    String filename = "struk/struk_" + System.currentTimeMillis() + ".txt";
    try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
      pw.println("           STRUK PEMBAYARAN");
      pw.println("═".repeat(40));
      for (MenuItem item : pesanan.getItems()) {
          if (!(item instanceof Diskon)) {
              pw.printf("%s x1 - Rp %.0f%n", item.getNama(), item.getHarga());
          }
      }
      pw.println("-".repeat(40));
      pw.printf("TOTAL BAYAR : Rp %.0f%n", pesanan.hitungTotal());
      pw.println("Terima kasih!");
    } catch (IOException e) {
        System.out.println("Gagal simpan struk.");
    }
  }
}