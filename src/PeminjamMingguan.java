public class PeminjamMingguan extends Peminjam {
    
    public PeminjamMingguan(String nama, String idPeminjam, double jumlahPinjaman, int lamaPinjaman){
        super(nama, idPeminjam, "Mingguan", jumlahPinjaman, lamaPinjaman);
    }

    @Override
    public double hitungAngsuranPokok(){
        return super.hitungAngsuranPokok();
    }

    public double hitungBunga(){
        return getJumlahPinjaman() * 0.5;
    }

    public double hitungTotalBayar(boolean tepatWaktu){
       double total = super.hitungTotalBayar(tepatWaktu);
       return total * getLamaPinjaman();
    }

}
