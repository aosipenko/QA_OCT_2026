package org.prog.session13;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.hamcrest.Matchers;
import org.prog.session13.dto.ResultsDto;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

// TODO: add location and login to request
// TODO: validate that street name and number are not null
// TODO: validate that sha256 has 64 symbols

public class MyRestTest {

    @Test
    public void testRestRequest() {
        RequestSpecification requestSpecification = RestAssured.given();
        requestSpecification.baseUri("https://randomuser.me/");
        requestSpecification.basePath("/api");
        requestSpecification.queryParam("inc", "gender,name,nat");
        requestSpecification.queryParam("noinfo");
        requestSpecification.queryParam("results", 3);

        Response response = requestSpecification.get();
        response.prettyPrint();

        List<String> genders = response.body().path("results[*].gender");
        System.out.println(genders);
        Assert.assertTrue(genders.contains("female"));

        ValidatableResponse validatableResponse = response.then();
        validatableResponse.statusCode(200);
        validatableResponse.body("results[*].gender",
                Matchers.hasItem("female"));
    }

    @Test
    public void testRestRequest2() {
        RequestSpecification requestSpecification = RestAssured.given();
        requestSpecification.baseUri("https://randomuser.me/");
        requestSpecification.basePath("/api");
        requestSpecification.queryParam("inc", "gender,name,nat");
        requestSpecification.queryParam("noinfo");
        requestSpecification.queryParam("results", 3);

        Response response = requestSpecification.get();
        response.prettyPrint();

        ResultsDto resultsDto = response.as(ResultsDto.class);

        Assert.assertEquals(resultsDto.getResults().size(), 3);
        resultsDto.getResults().get(0).setGender("female");
    }

    @Test
    public void testRestRequest3() {
        RequestSpecification requestSpecification = RestAssured.given();
        requestSpecification.baseUri("https://randomuser.me/");
        requestSpecification.basePath("/api");
        requestSpecification.queryParam("inc", "gender,name,nat");
        requestSpecification.queryParam("noinfo");

        Response response = requestSpecification.get();
        response.prettyPrint();

        String gender = response.body().path("results[0].gender");
        String nat = response.body().path("results[0].nat");
        String title = response.body().path("results[0].name.title");
        String first = response.body().path("results[0].name.first");
        String last = response.body().path("results[0].name.last");
    }

    @Test
    public void testRestRequest4() {
        ResultsDto dto = RestAssured.given()
                .baseUri("https://randomuser.me/")
                .basePath("/api")
                .queryParam("inc", "gender,name,nat")
                .queryParam("noinfo")
                .queryParam("results", 3)
                .get()
                .then()
                .statusCode(200)
                .body("results[*].gender", Matchers.hasItem("female"))
                .extract()
                .as(ResultsDto.class);
    }

    @Test
    public void chainDEmo() {
        ChainClass chainClass = new ChainClass();
        chainClass.setId("1")
                .setName("chain_1")
                .setValue("value_1");
        System.out.println(chainClass.toString());
    }
}
