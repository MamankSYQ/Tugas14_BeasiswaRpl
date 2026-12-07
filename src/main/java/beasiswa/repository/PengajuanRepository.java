package beasiswa.repository;

import beasiswa.model.Pengajuan;

/**
 * Penyimpanan data pengajuan.
 */
public interface PengajuanRepository {

    /**
     * Menyimpan pengajuan.
     *
     * @param p data pengajuan
     * @return id baris yang tersimpan
     */
    int simpan(Pengajuan p);
}
