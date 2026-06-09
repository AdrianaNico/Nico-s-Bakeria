import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AuditService {

    private static AuditService instanta; // SINGLETON

    private final String numeFisier = "audit.csv";

    private AuditService(){} //consructor privat pentru a nu fi creat din afara

    public static AuditService getInstance(){
        if (instanta == null){
            instanta = new AuditService();
        }
        return instanta;
    }

    //metoda care scrie in fisier
    public void scrieActiune(String numeActiune){
        try(FileWriter fileWriter = new FileWriter(numeFisier, true); // true = append
            PrintWriter printWriter = new PrintWriter(fileWriter)){

            LocalDateTime acum = LocalDateTime.now();
            DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            //sccriem in fisier
            printWriter.println(numeActiune + ", " + acum.format((format)));
        }catch(IOException e){
            System.out.println("Eroare la scrierea în fișierul de audit: " + e.getMessage());
        }
    }
}
