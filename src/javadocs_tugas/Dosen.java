package javadocs_tugas;


/**
 * Kelas untuk menyimpan informasi mengenai Dosen.
 */
public class Dosen {
    private String nama;
    private String nip;
    private String bidang;

    /**
     * Membuat objek Dosen baru.
     * 
     * @param nama nama dosen
     * @param nip nomor induk pegawai dosen
     * @param bidang bidang keahlian dosen
     */
    public Dosen(String nama, String nip, String bidang) {
        this.nama = nama;
        this.nip = nip;
        this.bidang = bidang;
    }

    /**
     * Mengambil nama dosen.
     * @return nama dosen
     */
    public String getNama() {
        return nama;
    }

    /**
     * Mengambil bidang keahlian dosen.
     * @return bidang keahlian
     */
    public String getBidang() {
        return bidang;
    }

    /**
     * Mengembalikan representasi string dari objek dosen.
     * @return string berisi informasi dosen
     */
    @Override
    public String toString() {
        return String.format("%s (%s) - %s", nama, nip, bidang);
    }
}
