package org.prog.session14.cucumber.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import org.prog.session14.cucumber.enums.GooglePageElements;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class DemoSteps {

    @Given("i click {}")
    public void enumStep(GooglePageElements pageElement) {
        System.out.println("i click " + pageElement.getSelector());
    }

    @Given("i create {string} user in DB")
    public void iCreateTestUserInDB(String username) {
        System.out.println("creating user " + username + " in DB");
        System.out.println("done");
    }

    @When("i login as that test user")
    public void iLoginAsThatTestUser() {
        System.out.println("setting username and password");
        System.out.println("done");
    }

    @Then("i am successfully logged in")
    public void iAmSuccessfullyLoggedIn() {
        System.out.println("user has logged in");
    }

    @Then("there is {int} user {string} in DB")
    public void userAmountCheck(int amount, String username) {
        System.out.println("user amount is " + amount);
        System.out.println("username is " + username);
    }

    @Then("data table one:")
    public void dataTableOne(DataTable dataTable) {
        List<String> strings = dataTable.asList(String.class);
        for (String string : strings) {
            System.out.println(">>>>>" + string);
        }
    }

    @Then("data table two:")
    public void dataTableTwo(DataTable dataTable) {
        Map<String, String> strings = dataTable.asMap(String.class, String.class);
        for (Map.Entry<String, String> entry : strings.entrySet()) {
            System.out.println(">>>>>" + entry.getKey() + " : " + entry.getValue());
        }

    }

    @Given("Before scenario")
    public void beforeScenario() {
        System.out.println("======================================");
    }
}
