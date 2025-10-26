package javadocs_tugas;

/**
 * Kelas yang mengatur jadwal kuliah, menghubungkan dosen, mahasiswa, dan mata kuliah.
 */
public class JadwalKuliah {
    private MataKuliah mataKuliah;
    private Dosen dosen;
    private String hari;
    private String jam;

    /**
     * Membuat jadwal kuliah baru.
     * 
     * @param mataKuliah objek mata kuliah
     * @param dosen dosen pengampu
     * @param hari hari pelaksanaan kuliah
     * @param jam jam pelaksanaan kuliah
     */
    public JadwalKuliah(MataKuliah mataKuliah, Dosen dosen, String hari, String jam) {
        this.mataKuliah = mataKuliah;
        this.dosen = dosen;
        this.hari = hari;
        this.jam = jam;
    }

    /**
     * Mengembalikan deskripsi jadwal dalam bentuk string.
     * @return string deskripsi jadwal
     */
    @Override
    public String toString() {
        return String.format("%s diajar oleh %s pada %s, pukul %s", 
                             mataKuliah.getNama(), dosen.getNama(), hari, jam);
    }
}