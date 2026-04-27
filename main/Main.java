package main;

import model.*;
import service.*;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        User user = new User();
        System.out.print("ID User: ");
        user.setUser_id(input.nextInt());
        input.nextLine();

        System.out.print("Nama User: ");
        user.setNama(input.nextLine());

        System.out.print("Email: ");
        user.setEmail(input.nextLine());

        System.out.print("Password: ");
        user.setPassword(input.nextLine());

        Anak anak = new Anak();
        System.out.print("ID Anak: ");
        anak.setAnakId(input.nextInt());
        input.nextLine();

        anak.setUserId(user.getUser_id());

        System.out.print("Nama Anak: ");
        anak.setNama(input.nextLine());

        System.out.print("Usia: ");
        anak.setUsia(input.nextInt());

        KebutuhanNutrisi nutrisi = new KebutuhanNutrisi();
        nutrisi.setAnakId(anak.getAnakId());
        nutrisi.hitungKebutuhan(anak.getUsia());

        List<Menu> menus = new ArrayList<>();

        Menu m1 = new Menu();
        m1.setMenuId(1);
        m1.setNamaMenu("Roti + Susu");
        m1.setKategori("Sarapan");
        m1.setKalori(300);
        m1.setProtein(10);
        m1.setVitamin(5);
        m1.setMineral(2);

        Menu m2 = new Menu();
        m2.setMenuId(2);
        m2.setNamaMenu("Nasi Ayam");
        m2.setKategori("Makan Siang");
        m2.setKalori(500);
        m2.setProtein(20);
        m2.setVitamin(7);
        m2.setMineral(3);

        menus.add(m1);
        menus.add(m2);

        List<Rekomendasi> rekoms = new ArrayList<>();
        for (Menu m : menus) {
            Rekomendasi r = new Rekomendasi();
            r.setAnakId(anak.getAnakId());
            r.setMenuId(m.getMenuId());
            r.setTanggal(new Date());
            rekoms.add(r);
        }

        MenuService service = new MenuService(menus, rekoms);

        System.out.println("\nHASIL");
        user.tampilkanUser();
        anak.tampilkanAnak();
        nutrisi.tampilkanNutrisi();

        service.tampilkanRekomendasi();
    }
}