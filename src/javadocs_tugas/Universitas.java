package javadocs_tugas;


import java.util.ArrayList;
import java.util.List;

/**
 * Kelas yang merepresentasikan universitas dan manajemen datanya.
 */
public class Universitas {
    private String nama;
    private List<Mahasiswa> mahasiswaList = new ArrayList<>();
    private List<Dosen> dosenList = new ArrayList<>();

    /**
     * Membuat objek Universitas baru.
     * 
     * @param nama nama universitas
     */
    public Universitas(String nama) {
        this.nama = nama;
    }

    /**
     * Menambahkan mahasiswa ke dalam daftar universitas.
     * 
     * @param m objek Mahasiswa yang akan ditambahkan
     */
    public void tambahMahasiswa(Mahasiswa m) {
        mahasiswaList.add(m);
    }

    /**
     * Menambahkan dosen ke dalam daftar universitas.
     * 
     * @param d objek Dosen yang akan ditambahkan
     */
    public void tambahDosen(Dosen d) {
        dosenList.add(d);
    }

    /**
     * Menampilkan daftar mahasiswa.
     */
    public void tampilkanMahasiswa() {
        System.out.println("Daftar Mahasiswa di " + nama + ":");
        for (Mahasiswa m : mahasiswaList) {
            System.out.println("- " + m);
        }
    }

    /**
     * Menampilkan daftar dosen.
     */
    public void tampilkanDosen() {
        System.out.println("Daftar Dosen di " + nama + ":");
        for (Dosen d : dosenList) {
            System.out.println("- " + d);
        }
    }
}