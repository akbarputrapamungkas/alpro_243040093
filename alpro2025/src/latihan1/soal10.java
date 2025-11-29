package latihan1;

public class soal10 {
    public static boolean apakahA(char karakter) {
        return karakter == 'a';
    }

    public static void main(String[] args) {
        char karakter1 = 'a';
        char karakter2 = 'b';

        System.out.println("Apakah karakter '" + karakter1 + "' adalah 'a'? " + apakahA(karakter1));
        System.out.println("Apakah karakter '" + karakter2 + "' adalah 'a'? " + apakahA(karakter2));
    }
    

}
