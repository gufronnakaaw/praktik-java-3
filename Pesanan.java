import java.util.ArrayList;

public class Pesanan {
  private ArrayList<MenuItem> items = new ArrayList<>();

  public void tambahItem(MenuItem item) {
    items.add(item);
  }

  public double hitungTotal() {
    double total = 0;
    double diskon = 0;

    Diskon promo = null;
    for (MenuItem item : items) {
        if (item instanceof Diskon) {
            promo = (Diskon) item;
        } else {
            total += item.getHargaSetelahDiskon();
        }
    }

    if (promo != null) {
        total = promo.terapkanDiskon(total);
        System.out.printf("Diskon %s diterapkan!%n", promo.getNama().replace(" (Diskon)", ""));
    }

    return total;
  }

  public void tampilkanStruk() {
    System.out.println("═".repeat(40));
    System.out.println("           STRUK PEMBAYARAN");
    System.out.println("═".repeat(40));
    
    for (MenuItem item : items) {
        if (!(item instanceof Diskon)) {
            System.out.printf("%s x1 - Rp %.0f%n", item.getNama(), item.getHarga());
        }
    }

    System.out.println("-".repeat(40));
    System.out.printf("TOTAL BAYAR : Rp %.0f%n", hitungTotal());
    System.out.println("═".repeat(40));
    System.out.println("Terima kasih telah berkunjung!\n");
  }

  public ArrayList<MenuItem> getItems() {
    return items;
  }
}