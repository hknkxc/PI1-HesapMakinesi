import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    /*
        ---------------------------------------------------------
        HAKAN'IN İLK JAVA ÇALIŞMALARI (ARŞİV)

        // Ehliyet Kontrolü:
        int dogumYili = 1995;
        int yas = 2026 - dogumYili;
        if (yas >= 18) { System.out.println("Ehliyet alabilirsiniz!"); }

        // İlk Ortalama Hesabı:
        int sayi1 = 50, sayi2 = 100;
        double ort = (sayi1 + sayi2) / 2.0;
        ---------------------------------------------------------
        */
        Scanner girdi = new Scanner(System.in);
        String devam = "e";

        // Eski kodlarını merak etme, mantığı burada yeni haliyle duruyor.

        while (devam.equalsIgnoreCase("e")) {
            System.out.println("\n--- Hakan'ın İşlem Merkezi ---");
            System.out.println("1-Topla  2-Çıkar  3-Çarp  4-Böl");
            System.out.print("İşlem seçiniz (1-4): ");
            int secim = girdi.nextInt();

            switch (secim) {
                case 1: // TOPLAMA
                    System.out.print("1. sayıyı girin: ");
                    int t1 = girdi.nextInt();
                    System.out.print("2. sayıyı girin: ");
                    int t2 = girdi.nextInt();
                    System.out.println("Sonuç: " + (t1 + t2));
                    break;

                case 2: // ÇIKARMA
                    System.out.print("1. sayıyı girin: ");
                    int c1 = girdi.nextInt();
                    System.out.print("2. sayıyı girin: ");
                    int c2 = girdi.nextInt();
                    System.out.println("Sonuç: " + (c1 - c2));
                    break;

                case 3: // ÇOKLU ÇARPMA
                    System.out.print("Kaç adet sayı çarpmak istiyorsunuz? ");
                    int adet = girdi.nextInt();
                    long carpimSonucu = 1;
                    for (int i = 1; i <= adet; i++) {
                        System.out.print(i + ". sayıyı girin: ");
                        int sayi = girdi.nextInt();
                        carpimSonucu = carpimSonucu * sayi;
                    }
                    System.out.println("Sonuç: " + carpimSonucu);
                    break;

                case 4: // BÖLME
                    System.out.print("Birinci sayı (Bölünen): ");
                    double b1 = girdi.nextDouble();
                    System.out.print("İkinci sayı (Bölen): ");
                    double b2 = girdi.nextDouble();
                    if (b2 != 0) {
                        System.out.println("Sonuç: " + (b1 / b2));
                    } else {
                        System.out.println("Hata: Sıfıra bölünme yapılamaz!");
                    }
                    break;

                default:
                    System.out.println("Lütfen 1-4 arasında geçerli bir işlem seçin!");
            } // Switch burada biter

            // --- BURASI YENİ: Sadece e veya h kabul eden bölüm ---
            boolean gecerliCevap = false;
            while (!gecerliCevap) {
                System.out.print("\nBaşka bir işlem yapmak ister misin? (e/h): ");
                devam = girdi.next().toLowerCase();

                if (devam.equals("e") || devam.equals("h")) {
                    gecerliCevap = true; // Doğru harf, döngüden çık
                } else {
                    System.out.println("Hata: '" + devam + "' geçerli bir cevap değil! Sadece 'e' veya 'h' girin.");
                }
            }
            // -----------------------------------------------------

        } // Ana WHILE döngüsü burada biter

        System.out.println("Program kapatıldı. Bugünlük yeter zaten!");
    }
}

