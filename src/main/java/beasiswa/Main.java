package beasiswa;

import beasiswa.model.Pengajuan;
import beasiswa.repository.JdbcPengajuanRepository;
import beasiswa.service.PengajuanService;
import java.util.Scanner;

/**
 * Aplikasi console untuk mengisi data diri pengajuan beasiswa.
 */
public final class Main {
    private Main() {
    }

    /**
     * @param args tidak dipakai
     */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        PengajuanService service = new PengajuanService(new JdbcPengajuanRepository());

        System.out.println("=== Pengajuan Beasiswa ===");
        try {
            System.out.print("Nama   : ");
            String nama = in.nextLine();
            System.out.print("NIM    : ");
            String nim = in.nextLine();
            System.out.print("Email  : ");
            String email = in.nextLine();
            System.out.print("IPK    : ");
            double ipk = Double.parseDouble(in.nextLine().trim().replace(',', '.'));
            System.out.print("Alasan : ");
            String alasan = in.nextLine();

            int id = service.ajukan(new Pengajuan(nama, nim, email, ipk, alasan));
            System.out.println("Berhasil! ID pengajuan: " + id);
        } catch (NumberFormatException e) {
            System.out.println("Gagal: IPK harus berupa angka");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Gagal: " + e.getMessage());
        }
    }
}
