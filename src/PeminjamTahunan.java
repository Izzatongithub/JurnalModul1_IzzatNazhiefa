public class PeminjamTahunan extends Peminjam {

    //override konstruktor
    public PeminjamTahunan(String nama, String idPeminjam, double jumlahPinjaman, int lamaPinjaman){
        super(nama, idPeminjam, "Tahunan", jumlahPinjaman, lamaPinjaman);
        setRewardBunga(jumlahPinjaman * 0.15);
        setDenda(jumlahPinjaman * 0.10);
    }

    @Override
    public double hitungBunga(){
        return getJumlahPinjaman() * 0.02;
    }

    @Override
    public double hitungReward(){
        return getJumlahPinjaman() * 0.15;
    }

    @Override
    public double hitungDenda(){
        return getJumlahPinjaman() * 0.10;
    }

    @Override
    public double hitungTotalBayar(boolean tepatWaktu){
        double bunga = hitungBunga();
        double total;

        if (tepatWaktu) {
            total = getJumlahPinjaman() + bunga - getRewardBunga();
        }else{
            total =     getJumlahPinjaman() + bunga + getDenda();
        }
        return total;
    }

}
