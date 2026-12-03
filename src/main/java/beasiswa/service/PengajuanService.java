package beasiswa.service;

import beasiswa.model.Pengajuan;
import beasiswa.repository.PengajuanRepository;

/**
 * Logika bisnis pengajuan beasiswa (validasi dan penyimpanan).
 */
public class PengajuanService {
    private static final String EMAIL_REGEX = "^[\\w.+-]+@[\\w.-]+\\.[A-Za-z]{2,}$";
    private final PengajuanRepository repo;

    /**
     * @param repo repository penyimpanan data
     */
    public PengajuanService(PengajuanRepository repo) {
        this.repo = repo;
    }

    /**
     * Mengajukan data diri beasiswa.
     *
     * @param p data pengajuan
     * @return id pengajuan yang tersimpan
     * @throws IllegalArgumentException jika nama/NIM kosong, email tidak valid,
     *                                  atau IPK di luar 0.00 - 4.00
     */
    public int ajukan(Pengajuan p) {
        if (p.getNama() == null || p.getNama().isBlank()) {
            throw new IllegalArgumentException("Nama wajib diisi");
        }
        if (p.getNim() == null || p.getNim().isBlank()) {
            throw new IllegalArgumentException("NIM wajib diisi");
        }
        if (p.getEmail() == null || !p.getEmail().matches(EMAIL_REGEX)) {
            throw new IllegalArgumentException("Email tidak valid");
        }
        if (p.getIpk() < 0 || p.getIpk() > 4) {
            throw new IllegalArgumentException("IPK harus 0.00 - 4.00");
        }
        return repo.simpan(p);
    }
}
