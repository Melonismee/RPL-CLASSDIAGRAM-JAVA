package model;

public class Menu {
    private int menu_id;
    private String nama_menu;
    private String kategori;
    private int kalori;
    private double protein;
    private double vitamin;
    private double mineral;

    public int getMenuId() {
        return menu_id;
    }

    public void setMenuId(int id) {
        this.menu_id = id;
    }

    public String getNamaMenu() {
        return nama_menu;
    }

    public void setNamaMenu(String n) {
        this.nama_menu = n;
    }

    public void setKategori(String k) {
        this.kategori = k;
    }

    public void setKalori(int k) {
        this.kalori = k;
    }

    public void setProtein(double p) {
        this.protein = p;
    }

    public void setVitamin(double v) {
        this.vitamin = v;
    }

    public void setMineral(double m) {
        this.mineral = m;
    }

    public void tampilkanMenu() {
        System.out.println("Menu: " + nama_menu);
        System.out.println("Kategori: " + kategori);
        System.out.println("Kalori: " + kalori);
        System.out.println("Protein: " + protein);
        System.out.println("Vitamin: " + vitamin);
        System.out.println("Mineral: " + mineral);
    }
}