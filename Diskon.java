public class Diskon extends MenuItem {
  private double persenDiskon;

  public Diskon(String nama, double persenDiskon) {
    super(nama + " (Diskon)", 0, "Diskon");
    this.persenDiskon = persenDiskon;
  }

  @Override
  public void tampilMenu() {
    System.out.printf("PROMO    : %s - Diskon %.0f%%%n", getNama().replace(" (Diskon)", ""), persenDiskon);
  }

  public double getPersenDiskon() {
    return persenDiskon;
  }

  public double terapkanDiskon(double totalSebelumDiskon) {
    return totalSebelumDiskon * (1 - persenDiskon / 100);
  }
}