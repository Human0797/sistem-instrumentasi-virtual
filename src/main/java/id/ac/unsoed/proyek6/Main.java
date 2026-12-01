package id.ac.unsoed.proyek6;

import java.util.Scanner;

public class Main {

    // Membaca angka desimal dari keyboard.
    // Bisa menerima "2.5" maupun "2,5", dan akan bertanya lagi kalau yang diketik bukan angka.
    public static double bacaAngka(Scanner input, String pertanyaan) {
        double angka = 0;
        boolean sudahBenar = false;

        while (sudahBenar == false) {
            System.out.print(pertanyaan);
            String teks = input.next();
            teks = teks.replace(',', '.');   // koma diganti titik

            try {
                angka = Double.parseDouble(teks);
                sudahBenar = true;
            } catch (NumberFormatException e) {
                System.out.println("Harus berupa angka. Coba lagi.");
            }
        }

        return angka;
    }

    // Mengubah amplitudo dan frekuensi sebuah gelombang.
    public static void aturGelombang(Scanner input, BentukGelombang gelombang) {
        System.out.println("\nMengatur gelombang " + gelombang.getNama());
        System.out.printf("Amplitudo sekarang: %.2f V, frekuensi sekarang: %.2f Hz%n",
                gelombang.getAmplitudo(), gelombang.getFrekuensi());

        double amplitudoBaru = bacaAngka(input, "Amplitudo baru (V): ");
        try {
            gelombang.setAmplitudo(amplitudoBaru);
            System.out.println("Amplitudo berhasil diubah.");
        } catch (IllegalArgumentException e) {
            // Pesan error berasal dari setter di BentukGelombang
            System.out.println("Ditolak: " + e.getMessage());
        }

        double frekuensiBaru = bacaAngka(input, "Frekuensi baru (Hz): ");
        try {
            gelombang.setFrekuensi(frekuensiBaru);
            System.out.println("Frekuensi berhasil diubah.");
        } catch (IllegalArgumentException e) {
            System.out.println("Ditolak: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Gelombang
        BentukGelombang sinus = new GelombangSinus(2.0, 50);
        BentukGelombang kotak = new GelombangKotak(2.0, 50);
        BentukGelombang segitiga = new GelombangSegitiga(2.0, 50);

        // Polimorfisme: semua gelombang disimpan dalam satu array bertipe induk.
        BentukGelombang[] daftar = {sinus, kotak, segitiga};

        // Bikin probe ceritanya
        KanalProbe ch1 = new KanalProbe("Channel 1", sinus);
        KanalProbe ch2 = new KanalProbe("Channel 2", kotak);

        // Djarum filter 2 kotak
        ch1.setFilter(new LowPassFilter());
        ch2.setFilter(new HighPassFilter());

        // Osi
        OsiloskopDigital osiloskop = new OsiloskopDigital();
        osiloskop.tambahProbe(ch1);
        osiloskop.tambahProbe(ch2);

        int pilihan = -1;

        while (pilihan != 0) {
            System.out.println("\n======================================");
            System.out.println(" SISTEM INSTRUMENTASI VIRTUAL");
            System.out.println("======================================");
            System.out.println("1. Tampilkan Channel 1 (" + ch1.getSumber().getNama() + ")");
            System.out.println("2. Tampilkan Channel 2 (" + ch2.getSumber().getNama() + ")");
            System.out.println("3. Ganti sumber Channel 1 menjadi Segitiga");
            System.out.println("4. Tampilkan parameter semua gelombang");
            System.out.println("5. Lepas Channel 2");
            System.out.println("6. Pasang kembali Channel 2");
            System.out.println("7. Atur amplitudo dan frekuensi gelombang");
            System.out.println("8. Pilih filter untuk sebuah channel");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();

            if (pilihan == 1) {
                osiloskop.tampilkanSinyal(ch1);
            } else if (pilihan == 2) {
                osiloskop.tampilkanSinyal(ch2);
            } else if (pilihan == 3) {
                ch1.setSumber(segitiga);
                System.out.println("Sumber Channel 1 sekarang gelombang segitiga.");
            } else if (pilihan == 4) {
                // Polimorfisme: objek berbeda diproses melalui tipe induk yang sama.
                for (int i = 0; i < daftar.length; i++) {
                    daftar[i].tampilkanParameterTeori();
                    System.out.println();
                }
            } else if (pilihan == 5) {
                osiloskop.hapusProbe(ch2);
                System.out.println("Channel 2 dilepas dari osiloskop.");
                System.out.println("Objek probe ch2 masih ada di program.");
            } else if (pilihan == 6) {
                osiloskop.tambahProbe(ch2);
                System.out.println("Channel 2 dipasang kembali.");
            } else if (pilihan == 7) {
                System.out.println("\nPilih gelombang yang diatur:");
                for (int i = 0; i < daftar.length; i++) {
                    System.out.println((i + 1) + ". " + daftar[i].getNama());
                }
                int nomor = (int) bacaAngka(input, "Nomor gelombang: ");

                if (nomor >= 1 && nomor <= daftar.length) {
                    aturGelombang(input, daftar[nomor - 1]);
                } else {
                    System.out.println("Nomor gelombang tidak tersedia.");
                }
            } else if (pilihan == 8) {
                int nomorChannel = (int) bacaAngka(input, "Channel berapa (1 atau 2): ");
                System.out.println("1. Low-pass");
                System.out.println("2. High-pass");
                System.out.println("3. Tanpa filter");
                int jenisFilter = (int) bacaAngka(input, "Pilih filter: ");

                KanalProbe probe = null;
                if (nomorChannel == 1) {
                    probe = ch1;
                } else if (nomorChannel == 2) {
                    probe = ch2;
                }

                if (probe == null) {
                    System.out.println("Channel tidak tersedia.");
                } else if (jenisFilter == 1) {
                    probe.setFilter(new LowPassFilter());
                    System.out.println(probe.getNama() + " memakai Low-pass.");
                } else if (jenisFilter == 2) {
                    probe.setFilter(new HighPassFilter());
                    System.out.println(probe.getNama() + " memakai High-pass.");
                } else if (jenisFilter == 3) {
                    probe.setFilter(null);
                    System.out.println(probe.getNama() + " tanpa filter.");
                } else {
                    System.out.println("Pilihan filter tidak tersedia.");
                }
            } else if (pilihan == 0) {
                System.out.println("Program selesai.");
            } else {
                System.out.println("Pilihan tidak tersedia.");
            }
        }

        input.close();
    }
}
