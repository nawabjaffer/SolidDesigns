package Singleton;

public interface ConnectionPool {

    public void initializePool();

    public DatabaseConnection getConnection();
}
