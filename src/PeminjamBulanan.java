public class PeminjamBulanan extends Peminjam {
        //override konstruktor
    public PeminjamBulanan(String nama, String idPeminjam, double jumlahPinjaman, int lamaPinjaman){
        super(nama, idPeminjam, "Bulanan", jumlahPinjaman, lamaPinjaman);
        setRewardBunga(jumlahPinjaman * 0.10);
        setDenda(jumlahPinjaman * 0.05);
    }

    @Override
    public double hitungBunga(){
        return getJumlahPinjaman() * 0.01;
    }

    @Override
    public double hitungReward(){
        return getJumlahPinjaman() * 0.10;
    }

    @Override
    public double hitungDenda(){
        return getJumlahPinjaman() * 0.05;
    }

    @Override
    public double hitungTotalBayar(boolean tepatWaktu){
        double bunga = hitungBunga();
        double total;

        if (tepatWaktu) {
            total = getJumlahPinjaman() + bunga - hitungReward();
        }else{
            total =     getJumlahPinjaman() + bunga + hitungDenda();
        }
        return total;
    }

}
