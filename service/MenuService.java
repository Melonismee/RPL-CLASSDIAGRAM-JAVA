package service;

import model.*;
import java.util.*;

public class MenuService implements RekomendasiService {

    private List<Menu> menus;
    private List<Rekomendasi> rekoms;

    public MenuService(List<Menu> menus, List<Rekomendasi> rekoms) {
        this.menus = menus;
        this.rekoms = rekoms;
    }

    @Override
    public void tampilkanRekomendasi() {
        System.out.println("\nRekomendasi Menu");

        for (Rekomendasi r : rekoms) {
            for (Menu m : menus) {
                if (m.getMenuId() == r.getMenuId()) {
                    m.tampilkanMenu();
                }
            }
        }
    }
}