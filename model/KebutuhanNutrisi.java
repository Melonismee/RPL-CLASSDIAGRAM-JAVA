package model;

public class KebutuhanNutrisi {
	private int nutrisi_id;
	private int anak_id;
	private int kalori;
    private double protein;
    private double vitamin;
    private double mineral;

    public void setAnakId(int id) {
        this.anak_id = id;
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

    public void hitungKebutuhan(int usia) {
        if (usia <= 8) {
            kalori = 1400;
            protein = 20;
            vitamin = 10;
            mineral = 5;
        } else {
            kalori = 1800;
            protein = 30;
            vitamin = 15;
            mineral = 7;
        }
    }

    public void tampilkanNutrisi() {
        System.out.println("Kalori: " + kalori);
        System.out.println("Protein: " + protein);
        System.out.println("Vitamin: " + vitamin);
        System.out.println("Mineral: " + mineral);
    }
}