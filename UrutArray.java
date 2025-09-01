public class UrutArray {

    static void gelembung(int[] kumpulan) {
        for (int i = 0; i < kumpulan.length - 1; i++) {
            for (int j = 0; j < kumpulan.length - i - 1; j++) {
                if (kumpulan[j] > kumpulan[j + 1]) {
                    int tukar = kumpulan[j];
                    kumpulan[j] = kumpulan[j + 1];
                    kumpulan[j + 1] = tukar;
                }
            }
        }
    }

    static void cetak(int[] data) {
        for (int nilai : data) {
            System.out.print(nilai + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] angka = {17, 4, 9, 1, 23, 11};
        gelembung(angka);
        cetak(angka);
    }
}
