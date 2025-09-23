// Nama : Musyaffa Falih Suryono
// NIM  : L0124113
// Program simulasi CPU Scheduler dan Task Manager

import os.core.Kernel;
import os.core.Process;
import os.ui.TaskManager;

public class PPBO_01_L0124113 {
    public static void main(String[] args) {
//        Inisialisasi object Kernel
        Kernel windowsKernel = new Kernel();

//        Inisialisasi object TaskManager dengan constructor object Kernel
        TaskManager myTaskManager = new TaskManager(windowsKernel);

//        Inisialisasi object Process
        System.out.println("[Pembuatan proses baru]");
        Process p1 = new Process(101, "Chrome", 500, "New");
        Process p2 = new Process(102, "VS Code", 300, "New");

//        Panggil method dari object Kernel untuk masukkan Object Process ke daftar proses
        windowsKernel.createProcess(p1);
        windowsKernel.createProcess(p2);
        System.out.println("[Tampilan Task Manager]");
        myTaskManager.printQueues();

//        Panggil method dari object Kernel untuk memproses Object Process
        System.out.println("[Jalankan proses terdepan]");
        windowsKernel.scheduleNextProcess();
        System.out.println("[Jalankan proses saat masih ada proses berjalan]");
        windowsKernel.scheduleNextProcess();
        myTaskManager.printQueues();

//        Panggil method dari object Kernel untuk menghapus Object Process
        System.out.println("[Hentikan proses untuk menjalankan proses lain]");
        windowsKernel.terminateProcess(p1);
        windowsKernel.scheduleNextProcess();
        windowsKernel.terminateProcess(p2);
        myTaskManager.printQueues();
        windowsKernel.terminateProcess(p2);
    }
}
