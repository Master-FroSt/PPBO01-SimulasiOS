package os.ui;
// Nama : Musyaffa Falih Suryono
// NIM  : L0124113
import os.core.Kernel;

public class TaskManager {
    Kernel kernel;

//    CONSTRUCTOR
    public TaskManager(Kernel kernel) {
        this.kernel = kernel;
    }

//    METHOD
    public void printQueues() {
        System.out.println("\n----- TASK MANAGER -----");
        System.out.println("Running Processes: " + kernel.getRunningProcess());
        System.out.println("Ready Queue: " + kernel.getReadyQueue());
        System.out.println("------------------------\n");
    }
}
