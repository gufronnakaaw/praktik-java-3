import java.util.ArrayList;

public class Menu {
  private ArrayList<MenuItem> daftarMenu = new ArrayList<>();

  public void tambahItem(MenuItem item) {
    daftarMenu.add(item);
  }

  public void tampilkanMenu() {
    if (daftarMenu.isEmpty()) {
        System.out.println("Menu masih kosong!");
        return;
    }

    System.out.println("═".repeat(50));
    System.out.println("              DAFTAR MENU RESTAURAN");
    System.out.println("═".repeat(50));
    
    for (MenuItem item : daftarMenu) {
        item.tampilMenu();
    }

    System.out.println("═".repeat(50));
  }

  public MenuItem cariItem(String nama) {
    for (MenuItem item : daftarMenu) {
        if (item.getNama().equalsIgnoreCase(nama)) {
            return item;
        }
    }
    return null;
  }

  public ArrayList<MenuItem> getDaftarMenu() {
    return daftarMenu;
  }
}