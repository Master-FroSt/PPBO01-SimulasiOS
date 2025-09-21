package os.core;
// Isi Identifier (ID unik), State (status), Priority, Program Counter (alamat instruksi berikutnya), Memory Pointers, Context Data, I/O Status Information, dan Accounting Information (process elapsed, time limit).

public class Process {
    int processID;
    String name;
    int memoryUsage;
    String status;
//    CONSTRUCTOR
    public Process(int processID, String name, int memoryUsage, String status) {
        this.processID = processID;
        this.name = name;
        this.memoryUsage = memoryUsage;
        this.status = status;
    }

//    METHOD
    void change(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return ("\nPID: " + this.processID +
                " | Name: " + this.name +
                " | Memory Usage: " + this.memoryUsage + "MB" +
                " | Status: " + this.status);
    }
}
