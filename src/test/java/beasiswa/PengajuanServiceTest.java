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

    @Test
    void namaKosong_ditolak() {
        Pengajuan p = valid();
        p.setNama(" ");
        assertThrows(IllegalArgumentException.class, () -> service.ajukan(p));
    }

    @Test
    void emailTidakValid_ditolak() {
        Pengajuan p = valid();
        p.setEmail("budi-at-mail");
        assertThrows(IllegalArgumentException.class, () -> service.ajukan(p));
    }

    @Test
    void ipkDiLuarRentang_ditolak() {
        Pengajuan p = valid();
        p.setIpk(4.5);
        assertThrows(IllegalArgumentException.class, () -> service.ajukan(p));
    }
}
