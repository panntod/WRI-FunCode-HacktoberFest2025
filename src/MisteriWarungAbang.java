public class MisteriWarungAbang {

    /**
     * Ditemukan sebuah catatan usang di balik laci kasir warung...
     *
     * --- Catatan Abang di Balik Laci Kasir ---
     *
     * "Orang bilang dapurku ini penuh rahasia. Mungkin benar...
     *
     * Setiap 'Bala-bala' atau 'Cireng' kulepas seharga tiga koin 500-an.
     * Si 'Gehu' yang pedasnya menggigit, butuh empat koin 500-an untuk menebusnya.
     * Sedangkan sang 'Tempe' sederhana, cukup dua koin 500-an saja.
     *
     * Tapi ada yang aneh di dapur ini.
     * Aku perhatikan, setiap kali lima bungkus gorengan terambil—tak peduli jenisnya—
     * satu 'Tempe' seolah lenyap dari tagihan, nilainya menguap begitu saja.
     *
     * Jika sepuluh bungkus yang diambil, ya... dua 'Tempe' yang nilainya menghilang.
     *
     * Di akhir hari, angka yang tertera di mesin kasir selalu jadi misteri.
     * Bisakah kau pecahkan, angka apa yang seharusnya muncul dari daftar pesanan ini?"
     */
    public static int rahasiaDapurAbang(String[] pesanan) {
        // Tidak ada petunjuk di sini.
        // Semua rahasia ada di dalam catatan di atas.
        // Good luck.
        int harga = 0;

        for (String acc : pesanan) {
            if(acc.equals("Bala-bala") || acc.equals("Cireng")) {
                harga += (500 * 3);
            } else if (acc.equals("Gehu")) {
                harga += (500 * 4);
            } else if (acc.equals("Tempe")) {
                harga += (500 * 2);
            }
        }

        int diskon = (pesanan.length / 5);
        harga -= (diskon * 500 * 2);

        return harga; // Angka ini sepertinya bukan jawaban yang benar.
    }

    public static void main(String[] args) {
        // Seseorang meninggalkan daftar pesanan ini di meja...
        String[] pesanan1 = {"Bala-bala", "Gehu", "Bala-bala", "Gehu", "Bala-bala"};
        System.out.println("Angka misterius untuk Pesanan 1: " + rahasiaDapurAbang(pesanan1)); // Harusnya keluar: 7500

        String[] pesanan2 = {"Cireng", "Tempe", "Cireng", "Cireng", "Tempe", "Cireng", "Tempe", "Cireng", "Tempe", "Cireng", "Tempe"};
        System.out.println("Angka misterius untuk Pesanan 2: " + rahasiaDapurAbang(pesanan2)); // Harusnya keluar: 12000
    }
}