public class Peminjam {
    private String nama;
    private String idPeminjam;
    private String status;
    private double jumlahPinjaman;
    private int lamaPinjaman;
    private double bunga;
    private double rewardBunga;
    private double denda;

    public Peminjam(String nama, String idPeminjam, String status, double jumlahPinjaman, int lamaPinjaman){
        this.nama = nama;
        this.idPeminjam = idPeminjam;
        this.status = status;
        this.jumlahPinjaman = jumlahPinjaman;
        this.lamaPinjaman = lamaPinjaman;
    }

    public double hitungAngsuranPokok(){
        return jumlahPinjaman / lamaPinjaman;
    }

    public double hitungAngsuranPokok(double biayaAdmin){
        return (jumlahPinjaman / lamaPinjaman) + biayaAdmin;
    }

    public double hitungBunga(){
        return jumlahPinjaman + lamaPinjaman;
    }

    public double hitungTotalBayar(boolean tepatWaktu){
         if (tepatWaktu == true) {
            return hitungAngsuranPokok() * 0.5;
        }else{
            return (hitungAngsuranPokok() * 0.2) ;
        }
    }

    public double getJumlahPinjaman(){
        return jumlahPinjaman;
    }

    public int getLamaPinjaman(){
        return lamaPinjaman * 10000;
    }

}
