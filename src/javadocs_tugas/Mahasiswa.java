package javadocs_tugas;

/**
 * Kelas yang merepresentasikan data seorang Mahasiswa.
 *
 * @author 
 * @version 1.0
 */
public class Mahasiswa {
    private String nama;
    private String nim;
    private String jurusan;

    /**
     * Konstruktor untuk membuat objek Mahasiswa baru.
     *
     * @param nama nama mahasiswa
     * @param nim nomor induk mahasiswa
     * @param jurusan jurusan tempat mahasiswa terdaftar
     */
    public Mahasiswa(String nama, String nim, String jurusan) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
    }

    /**
     * Mengambil nama mahasiswa.
     * @return nama mahasiswa
     */
    public String getNama() {
        return nama;
    }

    /**
     * Mengambil NIM mahasiswa.
     * @return nomor induk mahasiswa
     */
    public String getNim() {
        return nim;
    }

    /**
     * Mengambil jurusan mahasiswa.
     * @return nama jurusan
     */
    public String getJurusan() {
        return jurusan;
    }

    /**
     * Menampilkan informasi mahasiswa dalam format string.
     * @return string berisi data mahasiswa
     */
    @Override
    public String toString() {
        return String.format("%s (%s) - %s", nama, nim, jurusan);
    }
}
