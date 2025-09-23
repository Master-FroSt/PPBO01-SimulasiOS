package os.core;
// Nama : Musyaffa Falih Suryono
// NIM  : L0124113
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
