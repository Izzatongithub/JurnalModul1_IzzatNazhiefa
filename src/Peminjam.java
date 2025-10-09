public class Peminjam {

    //enkapsulasi
    private String nama;
    private String idPeminjam;
    private String status;
    private double jumlahPinjaman;
    private int lamaPinjaman;
    private double bunga;
    private double rewardBunga;
    private double denda;

    //konstruktor
    public Peminjam(String nama, String idPeminjam, String status, double jumlahPinjaman, int lamaPinjaman){
        this.nama = nama;
        this.idPeminjam = idPeminjam;
        this.status = status;
        this.jumlahPinjaman = jumlahPinjaman;
        this.lamaPinjaman = lamaPinjaman;
    }

    //method 
    //hitung angsuran pokok tanpa biaya atmin
    public double hitungAngsuranPokok(){
        return jumlahPinjaman / lamaPinjaman;
    }

    //overloading pake biaya admin
    public double hitungAngsuranPokok(double biayaAdmin){
        return (jumlahPinjaman / lamaPinjaman) + biayaAdmin;
    }

    //hitung bunga
    public double hitungBunga(){
        return bunga;
    }

    //hitung total bayar tepatwaktu
    public double hitungTotalBayar(boolean tepatWaktu){
        return getJumlahPinjaman() + hitungBunga();
    }

    public double hitungReward(){
        return rewardBunga;
    }

    public double hitungDenda(){
        return denda;
    }

    //getter
    public String getNama(){
        return nama;
    }

    public String getIdPeminjam(){
        return idPeminjam;
    }

    public String getStatus(){
        return status;
    }

    public double getJumlahPinjaman(){
        return jumlahPinjaman;
    }

    public int getLamaPinjaman(){
        return lamaPinjaman;
    }

    public double getRewardBunga(){
        return rewardBunga;
    }

    public double getDenda(){
        return denda;
    }

    //setter
    protected void setRewardBunga(double rewardBunga){
        this.rewardBunga = rewardBunga;
    }

    protected void setDenda(double denda){
        this.denda = denda;
    }

}
