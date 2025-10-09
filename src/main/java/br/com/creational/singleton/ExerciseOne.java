package br.com.creational.singleton;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class ExerciseOne {

    public static void main(String[] args) {
        // Every day example is Runtime.getRuntime();
        DbSingleton instance = DbSingleton.getInstance();
        Connection c = instance.getConnection();

        try (Statement statement = c.createStatement()){
            statement.execute(" create table students ( ID int primary key, name varchar(255), age int)");
            System.out.println("Create table students");

            int rows =  statement.executeUpdate("insert into students (ID, name, age) values (1,'Bryan', 50)");
            if(rows>0){
                System.out.println("insert into students values ('Bryan', 50)");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }
}
