package org.prog.session15;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.prog.session12.GooglePage;
import org.prog.session15.steps.DBSteps;
import org.prog.session15.steps.WebSteps;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import java.sql.DriverManager;
import java.sql.SQLException;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = "org.prog.session15.steps",
        plugin = {"pretty", "html:target/cucumber.html"}
)
public class CucumberRunner extends AbstractTestNGCucumberTests {

    private WebDriver driver;

    @BeforeSuite
    public void setUpDBConnection() throws SQLException {
        DBSteps.conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/db", "root", "password");
    }

    @BeforeSuite
    public void setUpGooglePage() throws SQLException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebSteps.googlePage = new GooglePage(driver);
    }

    @AfterSuite
    public void tearDownDBConnection() throws SQLException {
        DBSteps.conn.close();
    }

    @AfterSuite
    public void tearDownGooglePage() throws SQLException {
        driver.quit();
    }
}
