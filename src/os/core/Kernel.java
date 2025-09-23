package os.core;
// Nama : Musyaffa Falih Suryono
// NIM  : L0124113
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
        // Jalankan proses hanya jika ada dan ketika CPU tersedia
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

//        Validasi proses terminate
        if (removed) {
            System.out.println("Process " + p.name + " is terminated");
        } else {
            System.out.println("No process terminated");
        }
    }
//    GETTER
public ArrayList<Process> getReadyQueue() {
        return readyQueue;
    }

    public ArrayList<Process> getRunningProcess() {
        return runningProcess;
    }

}
