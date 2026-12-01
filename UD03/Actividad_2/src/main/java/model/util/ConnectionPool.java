package model.util;

import org.apache.commons.dbcp2.BasicDataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class ConnectionPool {
    private static final BasicDataSource dataSource = new BasicDataSource();

    static {
        dataSource.setUrl("jdbc:mysql://localhost:3306/pizzeria");
        dataSource.setUsername("root");
        dataSource.setPassword("root");

        // Configuración del pool
        dataSource.setInitialSize(5);   // conexiones iniciales
        dataSource.setMaxTotal(20);     // máximo de conexiones activas
        dataSource.setMaxIdle(10);      // máximo de conexiones inactivas
        dataSource.setMinIdle(2);       // mínimo de conexiones inactivas
        dataSource.setMaxWaitMillis(10000); // tiempo máximo de espera
    }

    public static Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    public static void close() throws SQLException {
        dataSource.close();
    }
}
