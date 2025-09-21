package os.core;
import java.util.ArrayList;

public class Kernel {
    ArrayList<Process> runningProcess;
    ArrayList<Process> readyQueue;

//    CONSTRUCTOR
    public Kernel() {
        runningProcess = new ArrayList<>();
        readyQueue = new ArrayList<>();
    }

//    METHOD
public void createProcess(Process p) {
        p.change("Ready");
        readyQueue.add(p);
        System.out.println("Process " + p.name + " has been created");
    }

    public void scheduleNextProcess() {
        // Jalankan proses jika ada dan saat CPU tersedia
        if (runningProcess.isEmpty() && !readyQueue.isEmpty()) {
//            Tambahkan proses paling depan dan hapus dari antrean
            Process p = readyQueue.getFirst();
            readyQueue.removeFirst();
            p.change("Running");
            runningProcess.add(p);
            System.out.println("Process " + p.name + " is running");
        } else if (!runningProcess.isEmpty()){
            System.out.println("CPU is busy");
        } else {
            System.out.println("No process to run");
        }
    }

    public void terminateProcess(Process p) {
        boolean removed = runningProcess.remove(p);

        if (removed) {
            System.out.println("Process " + p.name + " is terminated");
        } else {
            System.out.println("No process terminated");
        }
    }
    public void printQueues() {
        System.out.println("\n----- SYSTEM STATE -----");
        System.out.println("Running Processes: " + runningProcess);
        System.out.println("Ready Queue: " + readyQueue);
        System.out.println("------------------------\n");
    }
}