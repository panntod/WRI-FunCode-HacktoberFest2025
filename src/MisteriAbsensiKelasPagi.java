import java.util.*;

public class MisteriAbsensiKelasPagi {

    /**
     * Sebagai Ketua Tingkat yang bertanggung jawab, kamu menemukan selembar kertas absensi
     * yang sangat kacau untuk kelas pagi paling keramat. Di baliknya, ada coretan tangan
     * yang tampaknya adalah "Kode Etik Bisikan Gaib" yang diwariskan turun-temurun.
     *
     * --- Kode Etik Bisikan Gaib ---
     *
     * "Dengarlah, wahai penerusku...
     *
     * Kehadiran 'Sang Dosen' adalah mutlak. Tanpa tanda tangannya, sesi ini dianggap fana.
     *
     * Namun, waspadalah terhadap 'Entitas Oren' yang kadang menyelinap masuk. Jika jejaknya
     * terdeteksi, seluruh absensi hari itu dianggap terkutuk dan tidak sah, tanpa kecuali.
     * Kekacauan adalah nama tengahnya.
     *
     * Setiap jiwa di kelas ini hanya boleh beresonansi paling banyak dua kali.
     * Sekali untuk raganya sendiri, dan sekali lagi untuk meminjamkan suaranya pada sahabat
     * yang sedang berhalangan. Lebih dari itu adalah sebuah pengkhianatan.
     *
     * Akan tetapi, semua aturan main berubah jika 'Si Pengawas Ketat' turut hadir.
     * Keberadaannya membatalkan semua 'bisikan gaib'. Di bawah tatapan matanya yang tajam,
     * setiap jiwa hanya boleh beresonansi TEPAT SATU KALI. Tidak ada kompromi.
     *
     * Tugasmu berat, Ketua Tingkat. Tentukan, apakah daftar kehadiran di depan matamu ini
     * 'sahih' atau hanya 'ilusi'?"
     *
     * Petunjuk Nama Kode:
     * - Sang Dosen: "PakDosen"
     * - Entitas Oren: "KucingOren"
     * - Si Pengawas Ketat: "BuPengawas"
     *
     */
    public static boolean validasiBisikanGaib(String[] daftarHadir) {
        // Logika sucimu dimulai di sini.
        // Tidak ada bantuan di dalam kegelapan ini.
        // Coretan di atas adalah satu-satunya cahayamu.

        List<String> absensi = Arrays.asList(daftarHadir);

        if(absensi.contains("PakDosen")) {
            if (absensi.contains("KucingOren")) {
                return false;
            }

            if (absensi.contains("BuPengawas")) {
                Set<String> seenAbsensi = new HashSet<>();
                for (String acc : absensi) {
                    if(seenAbsensi.contains(acc)) {
                        return false;
                    }

                    seenAbsensi.add(acc);
                }
            } else {
                HashMap<String, Integer> jiwa = new HashMap<String, Integer>();
                for (String acc : absensi) {
                    if (jiwa.get(acc) != null) {
                        jiwa.put(acc, jiwa.get(acc) + 1);
                    } else {
                        jiwa.put(acc, 1);
                    }
                }

                for (String key : jiwa.keySet()) {
                    if (jiwa.get(key) > 2) {
                        return false;
                    }
                }

            }

            return true;
        }

        return false; // Tentu saja ini bukan jawaban untuk semua kasus.
    }

    public static void main(String[] args) {
        // Beberapa lembar absensi yang ditemukan berserakan...

        // Kasus 1: Hari yang normal dan damai.
        String[] kasus1 = {"Andi", "Budi", "Caca", "PakDosen"};
        System.out.println("Status Absensi 1: " + (validasiBisikanGaib(kasus1) ? "Sahih" : "Ilusi")); // Harusnya keluar: Sahih

        // Kasus 2: Ada satu 'bisikan gaib' dari Andi untuk temannya.
        String[] kasus2 = {"Andi", "Budi", "Andi", "Caca", "PakDosen"};
        System.out.println("Status Absensi 2: " + (validasiBisikanGaib(kasus2) ? "Sahih" : "Ilusi")); // Harusnya keluar: Sahih

        // Kasus 3: Kelas tanpa dosen. Apakah ini kelas?
        String[] kasus3 = {"Andi", "Budi", "Caca"};
        System.out.println("Status Absensi 3: " + (validasiBisikanGaib(kasus3) ? "Sahih" : "Ilusi")); // Harusnya keluar: Ilusi

        // Kasus 4: Hari ketika kekacauan datang.
        String[] kasus4 = {"Andi", "PakDosen", "KucingOren", "Budi"};
        System.out.println("Status Absensi 4: " + (validasiBisikanGaib(kasus4) ? "Sahih" : "Ilusi")); // Harusnya keluar: Ilusi

        // Kasus 5: Budi terlalu baik hati, membantu terlalu banyak teman.
        String[] kasus5 = {"Budi", "Caca", "Budi", "Dedi", "Budi", "PakDosen"};
        System.out.println("Status Absensi 5: " + (validasiBisikanGaib(kasus5) ? "Sahih" : "Ilusi")); // Harusnya keluar: Ilusi

        // Kasus 6: Ada pengawas, 'bisikan gaib' tidak lagi diizinkan.
        String[] kasus6 = {"Andi", "Budi", "Andi", "PakDosen", "BuPengawas"};
        System.out.println("Status Absensi 6: " + (validasiBisikanGaib(kasus6) ? "Sahih" : "Ilusi")); // Harusnya keluar: Ilusi
        
        // Kasus 7: Ada pengawas dan semua orang jujur.
        String[] kasus7 = {"Andi", "Budi", "PakDosen", "BuPengawas"};
        System.out.println("Status Absensi 7: " + (validasiBisikanGaib(kasus7) ? "Sahih" : "Ilusi")); // Harusnya keluar: Sahih
    }
}