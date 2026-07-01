public class Penghuni {

    private String nama;
    private String noKTP;
    private String noKamar;

    public Penghuni(String nama, String noKTP, String noKamar) {
        this.nama = nama;
        this.noKTP = noKTP;
        this.noKamar = noKamar.toUpperCase();
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setNoKamar(String noKamar) {
        this.noKamar = noKamar.toUpperCase();
    }

    public String getNama() {
        return nama;
    }

    public String getNoKTP() {
        return noKTP;
    }

    public String getNoKamar() {
        return noKamar;
    }

    public String displayInfo() {
        return "Nama       : " + nama +
               "\nNo. KTP    : " + noKTP +
               "\nNo. Kamar  : " + noKamar;
    }

    public String displayInfo(String catatan) {
        return displayInfo() + "\nCatatan    : " + catatan;
    }
}