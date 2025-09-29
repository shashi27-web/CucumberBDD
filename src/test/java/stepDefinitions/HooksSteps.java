package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HooksSteps {

   @Before
    public void setup()
    {
        System.out.println("launch chrome browser");
        System.out.println("Entered URL of the application");
    }

    @After
    public void teardown()
    {
        System.out.println("closed browser");
    }


    @Given("User is on add customer page")
    public void user_is_on_add_customer_page()  {
      System.out.println("User is on add customer page");
    }

    @When("User fills the customer details")
    public void user_fills_the_customer_details() {
        System.out.println("User fills the customer details");
    }
    @Then("customer is added")
    public void customer_is_added() {
        System.out.println("customer is added");
    }



    @Given("User is on edit customer page")
    public void user_is_on_edit_customer_page() {
        System.out.println("User is on edit customer pag");
    }
    @When("User edited the customer details")
    public void user_edited_the_customer_details() {
        System.out.println("User edited the customer details");
    }
    @Then("customer is updated")
    public void customer_is_updated() {
        System.out.println("customer is updated");
    }


    @Given("User is on delete customer page")
    public void user_is_on_delete_customer_page() {
        System.out.println("User is on delete customer page");
    }
    @When("User delete the customer details")
    public void user_delete_the_customer_details() {
        System.out.println("User delete the customer details");
    }
    @Then("customer is deleted")
    public void customer_is_delete() {
        System.out.println("customer is deleted");
    }


}
