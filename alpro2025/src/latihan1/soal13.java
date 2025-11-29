package latihan1;


public class soal13 {

    /**
     * Mengembalikan nama hari kemarin berdasarkan nama hari saat ini dalam bahasa Indonesia.
     * Input yang diterima: senin, selasa, rabu, kamis, jumat, sabtu, ahad (tidak sensitif terhadap huruf besar/kecil)
     * @param hariSekarang nama hari saat ini
     * @return nama hari kemarin
     */
    public String lastday(String hariSekarang) {
        if (hariSekarang == null) {
            throw new IllegalArgumentException("Nama hari tidak boleh null");
        }
        String hari = hariSekarang.toLowerCase();
        switch(hari) {
            case "senin":
                return "ahad";
            case "selasa":
                return "senin";
            case "rabu":
                return "selasa";
            case "kamis":
                return "rabu";
            case "jumat":
                return "kamis";
            case "sabtu":
                return "jumat";
            case "ahad":
                return "sabtu";
            default:
                throw new IllegalArgumentException("Nama hari tidak valid: " + hariSekarang);
        }
    }

    // Contoh penggunaan
    public static void main(String[] args) {
        soal13 util = new soal13();
        String[] hariUji = {"senin", "selasa", "rabu", "kamis", "jumat", "sabtu", "ahad"};
        for (String hari : hariUji) {
            System.out.println("Kemarin dari " + hari + " adalah " + util.lastday(hari));
        }
    }
}


