// Nama : Musyaffa Falih Suryono
// NIM  : L0124113

// Program mengenai Task Manager dengan Class, Object, Method, Package, dan Constructor
// Paket PCB menyimpan proses
// Import

import os.core.Kernel;
import os.core.Process;

public class PPBO_01_L0124113 {
    public static void main(String[] args) {
        // 1. Initialize our Kernel
        Kernel kernel = new Kernel();

        // 2. Create some processes
        // In a real OS, status would start as "New"
        Process p1 = new Process(101, "Chrome", 500, "New");
        Process p2 = new Process(102, "VS Code", 300, "New");
        Process p3 = new Process(103, "Spotify", 150, "New");

        // 3. Use the kernel to create the processes (adds them to the ready queue)
        kernel.createProcess(p1);
        kernel.createProcess(p2);
        kernel.createProcess(p3);

        // Let's see the state of our system
        kernel.printQueues();

        // 4. Run the scheduler to get the first process running
        kernel.scheduleNextProcess();
        kernel.printQueues();

        // Try to schedule again - it shouldn't work because a process is already running
        kernel.scheduleNextProcess();

        // 5. Terminate the currently running process (p1 has PID 101)
        kernel.terminateProcess(p1);
        kernel.printQueues();

        // 6. Now that no process is running, the scheduler can run again
        kernel.scheduleNextProcess();
        kernel.printQueues();
    }
}

// Class