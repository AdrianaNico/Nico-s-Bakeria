import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfiguration {
    private static Connection databaseConnection;

    private DatabaseConfiguration(){}; //constructor privat

//daca nu avem conexiunea, o creeaza. daca o avem, o returneaza
    public static Connection getDatabaseConfiguration(){
        try{
            if(databaseConnection == null || databaseConnection.isClosed()){
                String url = "jdbc:postgresql://localhost:5432/Nico'sBakeria_db";
                String user = "adriana";
                String password = "adriana";

                databaseConnection = DriverManager.getConnection(url, user, password);
                System.out.println("✅ Conexiune la PostgreSQL realizată cu succes!");
            }
        }catch (SQLException e){
            System.err.println("❌ Eroare la conectarea la baza de date: " + e.getMessage());
            e.printStackTrace();
        }
        return databaseConnection;
    }

//inchidem baza de date

    public static void closeDatebaseConnection(){
        try{
            if(databaseConnection != null && !databaseConnection.isClosed()){
                databaseConnection.close();
                System.out.println("🔒 Conexiunea la baza de date a fost închisă.");
            }
        }catch (SQLException e){
            System.err.println("❌ Eroare la închiderea conexiunii: " + e.getMessage());
        }
    }
}
