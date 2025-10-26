package javadocs_tugas;


/**
 * Program Sederhana Universitas
 * @author Muhamad Febrian Nugraha
 * @version 1.0
 */
public class Main {
    /**
     * Metode utama untuk menjalankan program.
     * 
     * @param args argumen baris perintah
     */
    public static void main(String[] args) {
        Universitas univ = new Universitas("Universitas Komputer Indonesia");

        Mahasiswa m1 = new Mahasiswa("Febrian Nugraha", "10122202", "Informatika");
        Mahasiswa m2 = new Mahasiswa("Tukmo", "10122203", "Sistem Informasi");

        Dosen d1 = new Dosen("Dr. Andi Pratama", "19851101", "Pemrograman Dasar Sains Data");
        Dosen d2 = new Dosen("Ir. Lina Wahyuni", "19800412", "Pemrograman Basis Data");

        MataKuliah mk1 = new MataKuliah("IF-6", "Algoritma dan Struktur Data", 3);
        JadwalKuliah jadwal1 = new JadwalKuliah(mk1, d1, "Senin", "08:00");

        univ.tambahMahasiswa(m1);
        univ.tambahMahasiswa(m2);
        univ.tambahDosen(d1);
        univ.tambahDosen(d2);

        univ.tampilkanMahasiswa();
        univ.tampilkanDosen();

        System.out.println("Jadwal: " + jadwal1);
    }
}