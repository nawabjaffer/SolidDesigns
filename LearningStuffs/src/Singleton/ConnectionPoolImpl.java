package Singleton;

import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantLock;

public class ConnectionPoolImpl implements ConnectionPool {
    static ConnectionPoolImpl obj;
    static ReentrantLock lock = new ReentrantLock();
    int maximumConnections;
    private ArrayList<DatabaseConnection> databaseConnectionPool = new ArrayList<>();


    private ConnectionPoolImpl(int mxsize) {
        this.maximumConnections = mxsize;
        initializePool();

    }

    @Override
    public void initializePool() {
        for(int i=0;i<maximumConnections;i++) {
            databaseConnectionPool.add(new DatabaseConnection(i,true));
        }

    }

    @Override
    public DatabaseConnection getConnection() {
        for(DatabaseConnection connection : databaseConnectionPool) {
            if(connection.isAvailable == true)
            {
                connection.isAvailable = false;
                return connection;
            }


        }
        return null; // no available connection
    }

    @Override
    public void releaseConnection(DatabaseConnection connection) {
        connection.isAvailable = true;

    }

    @Override
    public int getAvailableConnectionsCount() {
        int count = 0;
        for(DatabaseConnection conn : databaseConnectionPool) {
            if(conn.isAvailable == true)
                count++;
        }

        return count;
    }

    @Override
    public int getTotalConnectionsCount() {
        return databaseConnectionPool.size();
    }

    public static  ConnectionPoolImpl getInstance(int maxConnections) {

        if(obj==null) {
            lock.lock();
            if(obj==null) {
                obj = new ConnectionPoolImpl(maxConnections);
            }
            lock.unlock();

        }

        return obj;
    }

    public static void resetInstance() {
        obj = null;
    }


}