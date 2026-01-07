package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {

        System.out.println( "Hello World!" );
        selectAllDemo();
        //INSERT INTO `student`(`id`, `name`, `email`) VALUES ('[value-1]','[value-2]','[value-3]')
    }

    public static void selectAllDemo()
    {
        System.out.println("JDBC Demo");
        String sqlSelectAllPersons = "select * from student";
        String connectionUrl = "jdbc:mysql://localhost:3306/jdbcexample";

        try(Connection conn = DriverManager.getConnection(connectionUrl,"root","")) {
            System.out.println("Connection has been established.");
        } catch (SQLException e)
        {
            System.out.println("connection is not suuccessful" + e.getMessage());
        }

    }
}
