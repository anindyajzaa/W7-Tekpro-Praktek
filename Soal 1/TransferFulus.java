class Account {
    int balance = 150;
}

public class TransferFulus {
    public static void main(String[] args) throws InterruptedException {
        Account acc1 = new Account();
        Account acc2 = new Account();

        // Thread 1: Menjumlahkan/ transfer fulus dari acc1 ke acc2
        Thread t1 = new Thread(() -> {
            synchronized (acc1) { // Mengunci objek acc1 agar tidak dapat diakses thread lain
                System.out.println("Thread 1 sedang mengunci acc1");
                try { Thread.sleep(100); } catch (Exception e) {} // Simulasi dengan memberikan jeda. 
                // Thread.sleep() bisa menimbulkan InterruptedException, maka harus ditangani dengan try-catch.

                synchronized (acc2) { // Mengunci objek acc2 setelah acc1 berhasil dikunci
                    System.out.println("Thread 1 berhasil mengunci acc2 dan mentransfer saldo");
                    acc2.balance += acc1.balance; //menambahkan saldo acc1 ke acc2
                }
            }
        });

        // Thread 2: Menjumlahkan/ transfer fulus dari acc2 ke acc1
        Thread t2 = new Thread(() -> {
            synchronized (acc1) { // Mengunci acc1 terlebih dahulu
                System.out.println("Thread 2 sedang mengunci acc1");
                try { Thread.sleep(100); } catch (Exception e) {}

                synchronized (acc2) { // Mencoba mengunci acc2 setelah acc1
                    System.out.println("Thread 2  mengunci acc2 dan mentransfer saldo");
                    acc1.balance += acc2.balance; //menambahkan saldo acc2 ke acc1
                }
            }
        });

        t1.start();
        t2.start();
        // Menjalankan kedua thread secara paralel

        t1.join();
        t2.join();
        // Main thread menunggu sampai kedua thread selesai

        // Menampilkan saldo akhir kedua akun
        System.out.println("--- HASIL AKHIR ---");
        System.out.println("Saldo Akhir acc1: " + acc1.balance);
		System.out.println("Saldo Akhir acc2: " + acc2.balance);
    }
}
