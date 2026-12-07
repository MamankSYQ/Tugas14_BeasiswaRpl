package beasiswa.model;

/**
 * Data diri pengajuan beasiswa.
 */
public class Pengajuan {
    private String nama;
    private String nim;
    private String email;
    private double ipk;
    private String alasan;

    /**
     * Membuat data pengajuan.
     *
     * @param nama nama lengkap
     * @param nim nomor induk mahasiswa
     * @param email alamat email
     * @param ipk indeks prestasi kumulatif (0.00 - 4.00)
     * @param alasan alasan mengajukan beasiswa
     */
    public Pengajuan(String nama, String nim, String email, double ipk, String alasan) {
        this.nama = nama;
        this.nim = nim;
        this.email = email;
        this.ipk = ipk;
        this.alasan = alasan;
    }

    /** @return nama lengkap */
    public String getNama() {
        return nama;
    }

    /** @param nama nama lengkap */
    public void setNama(String nama) {
        this.nama = nama;
    }

    /** @return NIM */
    public String getNim() {
        return nim;
    }

    /** @param nim NIM */
    public void setNim(String nim) {
        this.nim = nim;
    }

    /** @return email */
    public String getEmail() {
        return email;
    }

    /** @param email email */
    public void setEmail(String email) {
        this.email = email;
    }

    /** @return IPK */
    public double getIpk() {
        return ipk;
    }

    /** @param ipk IPK */
    public void setIpk(double ipk) {
        this.ipk = ipk;
    }

    /** @return alasan pengajuan */
    public String getAlasan() {
        return alasan;
    }

    /** @param alasan alasan pengajuan */
    public void setAlasan(String alasan) {
        this.alasan = alasan;
    }
}
