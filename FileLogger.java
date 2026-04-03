import java.io.PrintWriter;
import java.util.Date;
public class FileLogger {
    public static void writeLog(String filename, String message) throws Exception {
        PrintWriter writer = new PrintWriter(filename);
        try {
            writer.println(new Date() + " " + message);
            throw new RuntimeException("Simulated write error");
        } finally {
            writer.close();
            System.out.println("Logger closed");
        }
    }
    public static void main(String[] args) {
        try {
            writeLog("log.txt", "Test message");
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
//finally guarantees that the file closes even if the error happens
