import java.util.ArrayList;

public class Pinjaman {
    private ArrayList<Peminjam> daftarPeminjam = new ArrayList<>();

    public void tambahPeminjam(Peminjam peminjam){
        daftarPeminjam.add(peminjam);
    }

    // public hitungSemuaAngsuran(boolean statusTepatWaktu){
    //     double total;
    //     if (statusTepatWaktu = true) {
    //         return total = super.getjumlahpinjaman() + hitungBunga() - (super.getjumlahpinjaman() * 5 / 100) + hitungAngsuranPokok();
    //     } else {
    //         return total = super.getjumlahpinjaman() + hitungBunga() + (super.getjumlahpinjaman() * 2 / 100) + hitungAngsuranPokok();
    //     }
    // }

    public hitungSemuaAngsuran(boolean[] statusTepatWaktu){
        for(Peminjam peminjam : daftarPeminjam){
            double total;
            if (statusTepatWaktu == true) {
                total = super
            }
        }
    }
    
}
