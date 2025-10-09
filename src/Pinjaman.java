import java.util.ArrayList;

public class Pinjaman {
    private ArrayList<Peminjam> daftarPeminjam = new ArrayList<>();

    //tambah peminjam
    public void tambahPeminjam(Peminjam peminjam){
        daftarPeminjam.add(peminjam);
    }

    //hitung semua angsuran
    public void hitungSemuaAngsuran(boolean[] statusTepatWaktu){
        int i = 0;
        for(Peminjam peminjam : daftarPeminjam){
            boolean status = statusTepatWaktu[i];
            
            double totalAngsuran = peminjam.hitungTotalBayar(status);

            System.out.println("=================================");
            System.out.println("Peminjam: " + peminjam.getNama());
            System.out.println("ID: " + peminjam.getIdPeminjam());
            System.out.println("Status: " + peminjam.getStatus());
            System.out.println("Jumlah Pinjaman: Rp " + String.format("%,.0f", peminjam.getJumlahPinjaman()));
            System.out.println("Tenor: " + peminjam.getLamaPinjaman() + " periode");
            System.out.println("Angsuran pokok per periode: Rp " + String.format("%,.0f", peminjam.hitungAngsuranPokok()));

            //cek status mingguan
            if (peminjam.getStatus() == "Mingguan") {
                System.out.println("Angsuran + Biaya Admin: Rp " + String.format("%,.0f", peminjam.hitungAngsuranPokok(10000)));
            }

            System.out.println("Bunga: Rp " + String.format("%,.0f", peminjam.hitungBunga()));

            //cek status, tepat waktu atau terlambat
            if (status) {
                System.out.println("Reward Bunga: Rp " + String.format("%,.0f", peminjam.getRewardBunga()));
            }else{
                System.out.println("Denda: Rp " + String.format("%,.0f", peminjam.getDenda()));
            }

            System.out.println("Status Bayar: " + (status ? "Tepat Waktu" : "Terlambat"));
            System.out.println("Total yang harus dibayar: Rp " + String.format("%,.0f", totalAngsuran));
            System.out.println("=================================\n");

            i++;
        }
    }
    
}
