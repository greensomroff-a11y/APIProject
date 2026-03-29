package com.omrbranch.stepdefinition;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.junit.Assert;

import com.omrbranch.endpoints.Endpoints;
import com.omrbranch.pojo.login.Login_Output_Pojo;
import com.omrbranch.utility.BaseClass;

import io.cucumber.java.en.*;
import io.restassured.response.Response;

public class TC001_LoginStep extends BaseClass {
  Response response;

  @Given("User add Headers")
  public void user_add_headers() {
    initRequest();
    addHeader("accept", "application/json");

  }

  @When("User Add BasicAuth Login")
  public void user_add_basic_auth_login() throws FileNotFoundException, IOException {
    addBasicAuth(getPropertyFileValue("username"), getPropertyFileValue("password"));
  }

  @When("User send the request {string}")
  public void user_send_the_request(String reqType) {
    response = sendRequest(reqType, Endpoints.LOGIN);
  }

  @Then("User should verify status Code is {int}")
  public void user_should_verify_status_code_is(int expStatusCode) {
    int actStatusCode = getStatusCode(response);
    Assert.assertEquals("Verify status Code", expStatusCode, actStatusCode);
  }

  @Then("User should verify login response contains first name as {string}")
  public void user_should_verify_login_response_contains_first_name_as(String expFirstName) {

    Login_Output_Pojo login_Output_Pojo = response.as(Login_Output_Pojo.class);
    String first_name = login_Output_Pojo.getData().getFirst_name();
    Assert.assertEquals("Verify first name in login response body", expFirstName, first_name);

  }

}
