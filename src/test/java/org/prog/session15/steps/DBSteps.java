package org.prog.session15.steps;

import io.cucumber.java.en.Given;
import org.prog.session13.dto.PersonDto;
import org.prog.session13.dto.ResultsDto;
import org.testng.Assert;

import java.sql.*;
import java.util.List;

public class DBSteps {

    public static Connection conn;

    @Given("store {string} in DB")
    public void storeThosePeopleInDB(String alias) throws SQLException {
        PreparedStatement stmt = conn.prepareStatement(
                "INSERT INTO Persons (FirstName, LastName, Title, Nat, Gender) VALUES (?, ?, ?, ?, ?)");

        List<PersonDto> persons = ((ResultsDto) DataHolder.data.get(alias)).getResults();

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

    @Given("pick one random person from DB as {string}")
    public void pickOneRandomPersonFromDB(String alias) throws SQLException {
        Statement stmt = conn.createStatement();
        ResultSet resultSet = stmt.executeQuery(
                "select * from Persons ORDER BY RAND() LIMIT 1");
        if (resultSet.next()) {
            String s = resultSet.getString("FirstName") + " " +
                    resultSet.getString("LastName");
            DataHolder.data.put(alias, s);
        } else {
            Assert.fail("no records found in table Persons");
        }
    }
}
