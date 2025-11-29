package latihan1;

public class soal12 {
    public static String nextDay(String hariSekarang) {
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu", "Ahad"};
        
        // Cari indeks hari sekarang
        int indeksSekarang = -1;
        for (int i = 0; i < hari.length; i++) {
            if (hari[i].equalsIgnoreCase(hariSekarang)) {
                indeksSekarang = i;
                break;
            }
        }
        
        // Jika hari sekarang tidak ditemukan, kembalikan null
        if (indeksSekarang == -1) {
            return null;
        }
        
        // Hitung indeks hari besok
        int indeksBesok = (indeksSekarang + 1) % hari.length;
        
        // Kembalikan hari besok
        return hari[indeksBesok];
    }

    public static void main(String[] args) {
        String hariSekarang = "Senin";
        String hariBesok = nextDay(hariSekarang);
        System.out.println("Hari besok: " + hariBesok);
    }
}
