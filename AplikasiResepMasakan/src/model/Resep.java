package model;

/**
 * Class Resep sebagai representasi data resep masakan.
 * Mencakup nama resep, bahan-bahan, dan langkah-langkah memasak.
 */
public class Resep {
    private String nama;
    private String bahan;
    private String langkah;

    /**
     * Constructor Resep
     * @param nama Nama resep masakan
     * @param bahan Daftar bahan yang diperlukan (dipisahkan dengan newline)
     * @param langkah Langkah-langkah memasak (dipisahkan dengan newline)
     */
    public Resep(String nama, String bahan, String langkah) {
        this.nama = nama;
        this.bahan = bahan;
        this.langkah = langkah;
    }

    // Getter dan Setter untuk atribut nama, bahan, dan langkah
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getBahan() {
        return bahan;
    }

    public void setBahan(String bahan) {
        this.bahan = bahan;
    }

    public String getLangkah() {
        return langkah;
    }

    public void setLangkah(String langkah) {
        this.langkah = langkah;
    }

    /**
     * Override toString untuk menampilkan nama resep di JList
     */
    @Override
    public String toString() {
        return nama;
    }
}
