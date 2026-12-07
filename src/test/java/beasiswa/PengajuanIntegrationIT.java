package beasiswa;

import static org.junit.jupiter.api.Assertions.assertTrue;

import beasiswa.model.Pengajuan;
import beasiswa.repository.JdbcPengajuanRepository;
import beasiswa.service.PengajuanService;
import org.junit.jupiter.api.Test;

class PengajuanIntegrationIT {
    private final PengajuanService service =
        new PengajuanService(new JdbcPengajuanRepository());

    @Test // IT-1 / TC-006
    void dataValid_tersimpanDiDatabase() {
        String nim = "V" + System.currentTimeMillis();
        int id = service.ajukan(
            new Pengajuan("Budi", nim, "budi@mail.com", 3.5, "Butuh biaya"));
        assertTrue(id > 0);
        // cek manual di DBeaver: baris dengan NIM tersebut muncul di tabel pengajuan
    }

    @Test // IT-2 / TC-007 dan TC-008
    void ipkBatasBawahDanAtas_tersimpanDiDatabase() {
        long t = System.currentTimeMillis();
        int idBawah = service.ajukan(
            new Pengajuan("Ani", "B0" + t, "ani@mail.com", 0.00, "Uji batas bawah"));
        int idAtas = service.ajukan(
            new Pengajuan("Ani", "B4" + t, "ani@mail.com", 4.00, "Uji batas atas"));
        assertTrue(idBawah > 0);
        assertTrue(idAtas > idBawah);
    }
}