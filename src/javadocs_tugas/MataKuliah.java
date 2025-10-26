package javadocs_tugas;

/**
 * Kelas yang merepresentasikan mata kuliah yang ditawarkan di universitas.
 */
public class MataKuliah {
    private String kode;
    private String nama;
    private int sks;

    /**
     * Membuat objek MataKuliah baru.
     * 
     * @param kode kode unik mata kuliah
     * @param nama nama mata kuliah
     * @param sks jumlah satuan kredit semester
     */
    public MataKuliah(String kode, String nama, int sks) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
    }

    /**
     * Mengambil nama mata kuliah.
     * @return nama mata kuliah
     */
    public String getNama() {
        return nama;
    }

    /**
     * Mengambil jumlah SKS.
     * @return jumlah SKS
     */
    public int getSks() {
        return sks;
    }

    @Override
    public String toString() {
        return String.format("%s - %s (%d SKS)", kode, nama, sks);
    }
}