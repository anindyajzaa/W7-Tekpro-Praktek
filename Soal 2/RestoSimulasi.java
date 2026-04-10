class Resto {

    private int chickenStock = 100; 
    // Variabel untuk menyimpan jumlah stok ayam. Nilai awalnya 100.

    public synchronized void serveCustomer(String cashierName) { 
    // synchronized digunakan agar hanya satu thread yang bisa menjalankan method ini pada satu waktu
    // Hal ini mencegah race condition saat beberapa kasir mengakses stok secara bersamaan

        if (chickenStock > 0) { 
        // Mengecek apakah stok ayam masih tersedia

            try { 
                Thread.sleep(10); 
            } catch (InterruptedException e) {} 
            // Memberikan jeda proses untuk mensimulasikan transaksi
            // sleep bisa menimbulkan InterruptedException sehingga harus ditangani dengan try-catch

            chickenStock--; 
            // Mengurangi stok ayam sebanyak 1 setelah berhasil menjual

            System.out.println(cashierName + " berhasil menjual 1 ayam. Sisa stok: " + chickenStock);
            // Menampilkan kasir yang berhasil menjual ayam dan sisa stok yang tersisa

        } else {

            System.out.println(cashierName + " gagal: Stok Habis!");
            // Jika stok ayam sudah habis maka kasir tidak bisa melakukan penjualan

        }
    }

    public int getRemainingStock() {
        return chickenStock;
        // Method untuk mengambil jumlah stok ayam yang tersisa
    }
}

public class RestoSimulasi {

    public static void main(String[] args) throws InterruptedException {

        Resto ayamJuicyLuicyGallagher = new Resto(); 
        // Membuat objek restoran dengan stok ayam awal 100

        Runnable task = () -> {

            for (int i = 0; i < 40; i++) { 
            // Setiap kasir mencoba menjual ayam sebanyak 40 kali

                ayamJuicyLuicyGallagher.serveCustomer(Thread.currentThread().getName());
                // Memanggil method serveCustomer dan menggunakan nama thread sebagai nama kasir

            }
        };

        Thread kasir1 = new Thread(task, "Kasir-A"); 
        Thread kasir2 = new Thread(task, "Kasir-B"); 
        Thread kasir3 = new Thread(task, "Kasir-C"); 
        // Membuat tiga thread yang mewakili tiga kasir

        kasir1.start();
        kasir2.start();
        kasir3.start();
        // start() digunakan untuk menjalankan ketiga thread secara paralel

        kasir1.join();
        kasir2.join();
        kasir3.join();
        // join() digunakan agar main thread menunggu sampai semua thread kasir selesai

        System.out.println("--- HASIL AKHIR STOK: " + ayamJuicyLuicyGallagher.getRemainingStock() + " ---");
        // Menampilkan jumlah stok ayam yang tersisa setelah semua kasir selesai melayani
    }
}