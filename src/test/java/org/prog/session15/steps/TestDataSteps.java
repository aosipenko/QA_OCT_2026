package org.prog.session15.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import org.prog.session13.dto.NameDto;
import org.prog.session13.dto.ResultsDto;

public class TestDataSteps {

    @Given("Customer users {string}")
    public void customerUsers(String alias, DataTable dataTable) {
        String firstName = dataTable.asMap().get("firstName");
        String lastName = dataTable.asMap().get("lastName");
        //..
        NameDto dto = new NameDto();
        dto.setFirst(firstName);
        dto.setLast(lastName);
        //..
        ResultsDto resultsDto = new ResultsDto();
        DataHolder.data.put(alias, resultsDto);
    }
}
