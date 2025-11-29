package semester3;

public class pertemuan2_latihan {

    public static int cariNilaiTerkecil(int[] arr) {
        int nilaiTerkecil = arr[0];
        
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < nilaiTerkecil) {
                nilaiTerkecil = arr[i];
            }
        }
        
        return nilaiTerkecil;
    }

    public static void main(String[] args) {
        int[] dataArray = {15, 17, 3, 3, 100, 10};
        
        int minimum = cariNilaiTerkecil(dataArray);
        
        System.out.println("Array data: [15, 17, 3, 100, 10]");
        System.out.println("Nilai elemen terkecil adalah: " + minimum);
    }
}