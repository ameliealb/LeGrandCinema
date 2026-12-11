package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    private static final String URL= "jdbc:mysql://109.234.166.12:3306/tima6358_mdipaolachauvet";
    private static final String USER="tima6358_mdipaolachauvet";
    private static final String PASSWORD="alanTuring2026";
    private static Connection instance;

    public static synchronized Connection getInstance() throws SQLException {
        if(instance==null || instance.isClosed()){
            instance=DriverManager.getConnection(URL,USER,PASSWORD);
        }
        return instance;
    }
    public static synchronized void fermer(){
        if(instance !=null){
            try {
                instance.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}