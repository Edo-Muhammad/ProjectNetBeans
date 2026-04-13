# ProjectNetBeans

Project Java NetBeans - OOP dengan Maven

## Struktur Project

```
ProjectNetBeans/
├── pom.xml
└── src/main/java/com/mycompany/projectnetbeans/
    ├── Main.java              ← Class utama (entry point)
    ├── Mahasiswa.java         ← Class Mahasiswa (NPM, Nama, IPK, Semester)
    └── akademi/
        └── MataKuliah.java    ← Class Mata Kuliah (Kode MK, Nama MK)
```

## Cara Link ke GitHub (NetBeans)

1. Buka NetBeans → klik kanan project → **Git** → **Initialize Repository**
2. Commit semua file: klik kanan → **Git** → **Commit**
3. Buat repo baru di GitHub
4. Di NetBeans: **Team** → **Remote** → **Push** → masukkan URL repo GitHub
5. Done ✅

## Output Program

```
=== Data Mahasiswa ===
NPM      : 2210101001
Nama     : Budi Santoso
IPK      : 3.75
Semester : 4

=== Data Mata Kuliah ===
Kode MK  : MK001
Nama MK  : Pemrograman Berorientasi Objek
```
