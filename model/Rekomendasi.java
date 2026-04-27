package model;

import java.util.Date;

public class Rekomendasi {
    private int rekomendasi_id;
    private int anak_id;
    private int menu_id;
    private Date tanggal;

    public void setAnakId(int id) {
        this.anak_id = id;
    }

    public void setMenuId(int id) {
        this.menu_id = id;
    }

    public int getMenuId() {
        return menu_id;
    }

    public void setTanggal(Date t) {
        this.tanggal = t;
    }
}