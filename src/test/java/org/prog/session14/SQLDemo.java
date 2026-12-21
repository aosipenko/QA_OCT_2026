package org.prog.session14;

import io.restassured.RestAssured;
import lombok.SneakyThrows;
import org.hamcrest.Matchers;
import org.prog.session13.dto.PersonDto;
import org.prog.session13.dto.ResultsDto;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.sql.*;
import java.util.List;

public class SQLDemo {

    private Connection conn;

    @SneakyThrows
    @BeforeSuite
    public void beforeSuite() {
        conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/db", "root", "password");
    }

    @SneakyThrows
    @AfterSuite
    public void afterSuite() {
        conn.close();
    }

    @SneakyThrows
    @Test
    public void dbTest() {
        Statement stmt = conn.createStatement();
        ResultSet resultSet = stmt.executeQuery("SELECT * FROM Contacts");
        while (resultSet.next()) {
            System.out.println(resultSet.getString("ContactType") + " "
                    + resultSet.getString("ContactValue"));
        }
    }

    @SneakyThrows
    @Test
    public void dbTest2() {
        Statement stmt = conn.createStatement();
        stmt.execute("INSERT INTO Persons (FirstName, LastName, Title, Nat, Gender) VALUES ('John', 'Doe', 'Mr', 'US', 'male')");
    }

    @SneakyThrows
    @Test
    public void dbTest3() {
        PreparedStatement stmt = conn.prepareStatement("INSERT INTO Persons (FirstName, LastName, Title, Nat, Gender) VALUES (?, ?, ?, ?, ?)");
        stmt.setString(1, "Jane");
        stmt.setString(2, "Doe");
        stmt.setString(3, "Mrs");
        stmt.setString(4, "US");
        stmt.setString(5, "female");
        stmt.execute();
    }

    @SneakyThrows
    @Test
    public void dbTest4() {
        ResultsDto dto = RestAssured.given()
                .baseUri("https://randomuser.me/")
                .basePath("/api")
                .queryParam("inc", "gender,name,nat")
                .queryParam("noinfo")
                .queryParam("results", 10)
                .get()
                .then()
                .statusCode(200)
                .body("results[*].gender", Matchers.hasItem("female"))
                .extract()
                .as(ResultsDto.class);

        PreparedStatement stmt = conn.prepareStatement("INSERT INTO Persons (FirstName, LastName, Title, Nat, Gender) VALUES (?, ?, ?, ?, ?)");
        List<PersonDto> persons = dto.getResults();

        for (PersonDto person : persons) {
            try {
                stmt.setString(1, person.getName().getFirst());
                stmt.setString(2, person.getName().getLast());
                stmt.setString(3, person.getName().getTitle());
                stmt.setString(4, person.getNat());
                stmt.setString(5, person.getGender());
                stmt.execute();
            } catch (Exception e) {
                System.out.println("failed to save " + person);
            }
        }
    }
}
