package br.com.creational.singleton;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbSingleton {

    private Connection con = null;

    //That guarantee that you have a lazyLoad (only initiate when called)
    // and thread safe (JVM instances only one static class in the heap)
    private static class LazyHolder {

        private static final DbSingleton INSTANCE = new DbSingleton();
    }

    // Here an example using singleton to connect to a database
    private DbSingleton() {
        try {
            String url = "jdbc:h2:mem:test";
            con = DriverManager.getConnection(url);
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public static DbSingleton getInstance() {
        return  LazyHolder.INSTANCE;
    }

    public Connection getConnection(){
        return con;
    }
}
