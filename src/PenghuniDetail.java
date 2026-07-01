public class PenghuniDetail extends Penghuni {

    private int lamaSewa;
    private int hariTelatBayar;

    public PenghuniDetail(String nama, String noKTP, String noKamar, int lamaSewa, int hariTelatBayar) {
        super(nama, noKTP, noKamar);
        this.lamaSewa = lamaSewa;
        this.hariTelatBayar = hariTelatBayar;
    }

    public int getLamaSewa() {
        return lamaSewa;
    }

    public int getHariTelatBayar() {
        return hariTelatBayar;
    }

    // SELEKSI - if-else
    public String getTipeKamar() {
        char kode = getNoKamar().charAt(0);
        if (kode == 'A') {
            return "kamar mandi luar";
        } else if (kode == 'B') {
            return "kamar mandi dalam";
        } else if (kode == 'C') {
            return "kamar mandi dalam + AC";
        } else {
            throw new IllegalArgumentException("Kode kamar tidak dikenali: " + getNoKamar());
        }
    }

    // SELEKSI - switch
    public int getHargaSewa() {
        switch (getNoKamar().charAt(0)) {
            case 'A':
                return 500000;
            case 'B':
                return 700000;
            case 'C':
                return 1000000;
            default:
                throw new IllegalArgumentException("Kode kamar tidak dikenali: " + getNoKamar());
        }
    }

    // POLYMORPHISM - OVERLOADING
    public int hitungTagihan() {
        return getHargaSewa() * lamaSewa;
    }

    public int hitungTagihan(double diskonPersen) {
        int totalNormal = hitungTagihan();
        int potongan = (int) (totalNormal * (diskonPersen / 100));
        return totalNormal - potongan;
    }

    public int hitungDenda() {
        int dendaPerHari = 20000;
        return hariTelatBayar * dendaPerHari;
    }

    // POLYMORPHISM - OVERRIDING
    @Override
    public String displayInfo() {
        return super.displayInfo() +
               "\nTipe Kamar : " + getTipeKamar() +
               "\nHarga/Bulan: Rp" + getHargaSewa() +
               "\nLama Sewa  : " + lamaSewa + " bulan" +
               "\nTotal Tagihan: Rp" + hitungTagihan() +
               "\nTelat Bayar: " + hariTelatBayar + " hari" +
               "\nDenda      : Rp" + hitungDenda() +
               "\nGRAND TOTAL: Rp" + (hitungTagihan() + hitungDenda());
    }
}