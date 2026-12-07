package beasiswa;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import beasiswa.model.Pengajuan;
import beasiswa.service.PengajuanService;
import org.junit.jupiter.api.Test;

class PengajuanServiceTest {
    private final PengajuanService service = new PengajuanService(p -> 1); // repo palsu

    private Pengajuan valid() {
        return new Pengajuan("Budi", "2301001", "budi@mail.com", 3.5, "Butuh biaya");
    }

    @Test
    void dataValid_berhasilDisimpan() {
        assertEquals(1, service.ajukan(valid()));
    }

    @Test // UT-1 / TC-001
    void namaKosong_ditolak() {
        Pengajuan p = valid();
        p.setNama(" ");
        assertThrows(IllegalArgumentException.class, () -> service.ajukan(p));
    }

    @Test // UT-2 / TC-002
    void nimKosong_ditolak() {
        Pengajuan p = valid();
        p.setNim("");
        assertThrows(IllegalArgumentException.class, () -> service.ajukan(p));
    }

    @Test // UT-3 / TC-003
    void emailTidakValid_ditolak() {
        Pengajuan p = valid();
        p.setEmail("budi123");
        assertThrows(IllegalArgumentException.class, () -> service.ajukan(p));
    }

    @Test // UT-4 / TC-004
    void ipkDiBawahNol_ditolak() {
        Pengajuan p = valid();
        p.setIpk(-1.34);
        assertThrows(IllegalArgumentException.class, () -> service.ajukan(p));
    }

    @Test // UT-5 / TC-005
    void ipkDiAtasEmpat_ditolak() {
        Pengajuan p = valid();
        p.setIpk(4.76);
        assertThrows(IllegalArgumentException.class, () -> service.ajukan(p));
    }
}