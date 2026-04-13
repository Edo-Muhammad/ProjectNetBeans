package com.mycompany.projectnetbeans.akademi;

public class MataKuliah {
    private String kodeMK;
    private String namaMK;

    public MataKuliah(String kodeMK, String namaMK) {
        this.kodeMK = kodeMK;
        this.namaMK = namaMK;
    }

    public String getKodeMK() { return kodeMK; }
    public void setKodeMK(String kodeMK) { this.kodeMK = kodeMK; }

    public String getNamaMK() { return namaMK; }
    public void setNamaMK(String namaMK) { this.namaMK = namaMK; }

    public void tampilkan() {
        System.out.println("Data Mata Kuliah");
        System.out.println("Kode Mata Kuliah  : " + kodeMK);
        System.out.println("Nama Mata Kuliah  : " + namaMK);
    }
}
