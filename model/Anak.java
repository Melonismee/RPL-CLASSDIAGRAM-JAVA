package model;

public class Anak extends Person {
    private int anak_id;
    private int user_id;
    private int usia;
    
    public int getAnakId() {
        return anak_id;
    }

    public void setAnakId(int id) {
        this.anak_id = id;
    }

    public void setUserId(int id) {
        this.user_id = id;
    }

    public int getUsia() {
        return usia;
    }

    public void setUsia(int usia) {
        this.usia = usia;
    }

    public void tampilkanAnak() {
        System.out.println("ID Anak: " + anak_id);
        System.out.println("Nama Anak: " + getNama());
        System.out.println("Usia: " + usia);
    }
}