import java.util.Scanner;

// Class SumTask digunakan sebagai thread untuk menghitung penjumlahan pada range tertentu
class SumTask extends Thread {

    private int start;       // angka awal yang akan dijumlahkan
    private int end;         // angka akhir yang akan dijumlahkan
    private int partialSum;  // menyimpan hasil penjumlahan sementara (hasil parsial)

    // Constructor untuk menerima range angka yang akan dijumlahkan oleh thread
    public SumTask(int start, int end) {
        this.start = start;
        this.end = end;
    }

    // Method run() akan dijalankan saat thread mulai bekerja
    public void run() {

        partialSum = 0; // inisialisasi hasil parsial

        // Melakukan perulangan dari angka start sampai end
        for (int i = start; i <= end; i++) {
            partialSum += i; // menjumlahkan setiap angka ke dalam partialSum
        }

        // Menampilkan tugas thread dan hasil parsial yang dihitung
        System.out.println(Thread.currentThread().getName() +
                " menjumlahkan dari " + start + " sampai " + end +
                " | Hasil Parsial: " + partialSum);
    }

    // Method untuk mengambil hasil parsial dari thread
    public int getPartialSum() {
        return partialSum;
    }
}

public class ParallelSum {

    public static void main(String[] args) throws InterruptedException {

        Scanner input = new Scanner(System.in); 
        // Scanner digunakan untuk menerima input dari user

        System.out.print("Masukkan jumlah thread: ");
        int jumlahThread = input.nextInt(); 
        // Input jumlah thread yang akan digunakan

        System.out.print("Masukkan angka akhir: ");
        int angkaAkhir = input.nextInt(); 
        // Input angka akhir yang akan dijumlahkan

        SumTask[] threads = new SumTask[jumlahThread]; 
        // Membuat array untuk menyimpan semua thread

        int range = angkaAkhir / jumlahThread; 
        // Menghitung jumlah angka yang akan dikerjakan setiap thread

        int start = 1; 
        // Penjumlahan selalu dimulai dari angka 1

        // Membagi tugas ke setiap thread
        for (int i = 0; i < jumlahThread; i++) {

            int end = start + range - 1; 
            // Menentukan batas akhir angka yang akan dijumlahkan oleh thread

            if (i == jumlahThread - 1) {
                end = angkaAkhir; 
                // Thread terakhir mengambil sisa range sampai angka akhir
            }

            threads[i] = new SumTask(start, end); 
            // Membuat thread dengan range angka tertentu

            threads[i].setName("Thread-" + (i + 1)); 
            // Memberi nama pada thread agar mudah dilihat di output

            // Menampilkan tugas yang akan dikerjakan thread
            System.out.println("Tugas " + threads[i].getName() +
                    ": Menjumlahkan " + start + " - " + end);

            threads[i].start(); 
            // Menjalankan thread

            start = end + 1; 
            // Menentukan angka awal untuk thread berikutnya
        }

        int totalSum = 0; 
        // Variabel untuk menyimpan hasil penjumlahan akhir

        // Mengambil hasil parsial dari setiap thread
        for (int i = 0; i < jumlahThread; i++) {

            threads[i].join(); 
            // join() memastikan thread selesai sebelum hasilnya diambil

            totalSum += threads[i].getPartialSum(); 
            // Menambahkan hasil parsial thread ke total hasil
        }

        // Menampilkan hasil akhir penjumlahan
        System.out.println("\nHasil Akhir Penjumlahan: " + totalSum);
        input.close();
    }
}