package org.prog.session13;

import lombok.SneakyThrows;
import org.testng.annotations.Test;

import java.sql.*;

//TODO: using previous homework
//TODO: create DB table phones
//TODO: during test: if goods id (артикул) is not found in DB - store it + price + model name
//TODO: if goods_id (артикул) is present in DB - assert price and model name equal present page data

public class SQLDemo {

    @SneakyThrows
    @Test
    public void dbTest() {
        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/db", "root", "password");
        Statement stmt = conn.createStatement();
        ResultSet resultSet = stmt.executeQuery("SELECT * FROM Contacts");
        while (resultSet.next()) {
            System.out.println(resultSet.getString("ContactType") + " "
                    + resultSet.getString("ContactValue"));
        }
        conn.close();
    }
}
