import java.sql.Connection;

public class DatabaseService {
    //instanta unica
    private static DatabaseService instance;
    private Connection connection;

    //constr privat
    private DatabaseService(){
        this.connection = DatabaseConnection.getDatabaseConnection();
    }

    //metoda de acces - singleton
    public static DatabaseService getInstance(){
        if(instance == null){
            instance = new DatabaseService();
        }
        return instance;
    }
}
