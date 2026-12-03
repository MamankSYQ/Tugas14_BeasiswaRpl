# Pengajuan Beasiswa - Fitur Isi Data Diri

Fitur dari SRS "PengajuanBeasiswa": mahasiswa mengisi data diri (nama, NIM, email, IPK, alasan)
yang divalidasi lalu disimpan ke MariaDB.

## Persiapan
1. Jalankan `db/schema.sql` di MariaDB.
2. (Opsional) atur env var `DB_URL`, `DB_USER`, `DB_PASS`.
   Default: `jdbc:mariadb://localhost:3306/beasiswa_db`, user `root`, password kosong.
3. Buka folder ini di NetBeans (File > Open Project), lalu Run `beasiswa.Main`.

## Perintah
```
mvn checkstyle:check   # lint
mvn test               # unit test (4 kasus, tanpa database)
mvn package            # build
```

## Dokumentasi API
Generate Javadoc: `mvn javadoc:javadoc` (hasil di `target/site/apidocs`).

### `PengajuanService.ajukan(Pengajuan p) : int`
Memvalidasi dan menyimpan pengajuan.

| Aturan | Error |
|---|---|
| Nama tidak boleh kosong | `IllegalArgumentException("Nama wajib diisi")` |
| NIM tidak boleh kosong | `IllegalArgumentException("NIM wajib diisi")` |
| Email harus format valid | `IllegalArgumentException("Email tidak valid")` |
| IPK 0.00 - 4.00 | `IllegalArgumentException("IPK harus 0.00 - 4.00")` |

Mengembalikan id baris yang tersimpan. Jika penyimpanan gagal (mis. NIM duplikat)
dilempar `IllegalStateException`.

### `PengajuanRepository.simpan(Pengajuan p) : int`
Kontrak penyimpanan; implementasi MariaDB ada di `JdbcPengajuanRepository`.

## Alur Git
```
git checkout -b feature/isi-data-diri
git push origin feature/isi-data-diri   # lalu buka Pull Request ke main
```
