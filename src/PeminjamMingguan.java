public class PeminjamMingguan extends Peminjam {
    
    //override konstruktor
    public PeminjamMingguan(String nama, String idPeminjam, double jumlahPinjaman, int lamaPinjaman){
        super(nama, idPeminjam, "Mingguan", jumlahPinjaman, lamaPinjaman);
        setRewardBunga(jumlahPinjaman * 0.05);
        setDenda(jumlahPinjaman * 0.02);
    }
    
    //override bunga
    @Override
    public double hitungBunga(){
        return getJumlahPinjaman() * 0.005;
    }

    @Override
    public double hitungReward(){
        return getJumlahPinjaman() * 0.05;
    }

    @Override
    public double hitungDenda(){
        return getJumlahPinjaman() * 0.02;
    }

    //override total bayar
    public double hitungTotalBayar(boolean tepatWaktu){
       double total;
       double bunga = hitungBunga();
       double adminTotal = getLamaPinjaman() * 10000;

       if (tepatWaktu) {
            total = (getJumlahPinjaman() + bunga - hitungReward()) + adminTotal;
        } else {
            total = (getJumlahPinjaman() + bunga + hitungDenda() + adminTotal);
        }
        return total;
    }

}
