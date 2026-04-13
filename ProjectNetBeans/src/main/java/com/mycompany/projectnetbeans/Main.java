package com.mycompany.projectnetbeans;

import com.mycompany.projectnetbeans.akademi.MataKuliah;

public class Main {
    public static void main(String[] args) {

        Mahasiswa mhs = new Mahasiswa("2410010430", "Muhammad Ridho Aqsha", 3.65, 4);

        mhs.tampilkan();
        System.out.println();

        MataKuliah mk1 = new MataKuliah("MK01", "Pemrograman Berorientasi Objek");
        MataKuliah mk2 = new MataKuliah("MK02", "Pemrograman WEB 2");
        MataKuliah mk3 = new MataKuliah("MK03", "Cloud Computing");

        mk1.tampilkan();
        System.out.println();
        mk2.tampilkan();
        System.out.println();
        mk3.tampilkan();
        System.out.println();
        System.out.println("__________________________________________");
    }
}
