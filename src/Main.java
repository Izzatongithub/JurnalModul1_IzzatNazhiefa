public class Main {
    public static void main(String[] args) throws Exception {
        Pinjaman pinjaman = new Pinjaman();

        Peminjam p1 = new PeminjamMingguan("Budi", "M001", 1000000,4);

        pinjaman.tambahPeminjam(p1);

        boolean[] statusPembayaran = {true};

        pinjaman.hitungSemuaAngsuran(statusPembayaran);

    }
}
