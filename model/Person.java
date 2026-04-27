package model;

public abstract class Person {
    private String nama;

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void tampilkanNama() {
        System.out.println("Nama: " + nama);
    }
}