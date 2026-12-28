package org.prog.session15.steps;

import io.cucumber.java.en.Given;
import io.restassured.RestAssured;
import org.prog.session13.dto.ResultsDto;

public class RestSteps {

    @Given("request {int} random people from randomuser service as {string}")
    public void requestRandomUsers(int amount, String alias) {
        ResultsDto dto = RestAssured.given()
                .baseUri("https://randomuser.me/")
                .basePath("/api")
                .queryParam("inc", "gender,name,nat")
                .queryParam("noinfo")
                .queryParam("results", amount)
                .get()
                .as(ResultsDto.class);
        DataHolder.data.put(alias, dto);
    }
}
