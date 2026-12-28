package org.prog.session15.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.prog.session12.GooglePage;
import org.testng.Assert;

public class WebSteps {

    public static GooglePage googlePage;

    @Given("open google main page")
    public void openGoogleMainPage() {
        googlePage.loadPage();
    }

    @Given("accept cookies if present")
    public void acceptCookiesIfPresent() {
        if (googlePage.isCookiesFormPresent()) {
            googlePage.acceptCookiesForm();
        } else {
            System.out.println("No cookies found, proceed");
        }
    }

    @When("set search input to {string} name and last name")
    public void setSearchInputToRandomUserNameAndLastName(String alias) {
        String firstLastName = DataHolder.data.get(alias).toString();
        googlePage.setSearchValue(firstLastName); //TODO: pass random person's credentials
    }

    @Then("search input has value of {string} name and last name")
    public void searchInputHasValueOfRandomUserNameAndLastName(String alias) {
        String firstLastName = DataHolder.data.get(alias).toString();
        Assert.assertEquals(googlePage.getSearchValue(), firstLastName);//TODO: pass random person's credentials
    }
}
