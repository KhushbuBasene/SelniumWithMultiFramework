package cucumberDetails;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class stepDefinitionHooks {
	
	//Before: It execute tc in Ascending order -1,0,1,2, before every scenario
	//After: It execute tc in Descending order 2,1,0,-1, after every scenario
	//BeforeStep: It will execute before every step
	//AfterStep: It will execute after every step
	
	@BeforeStep
	@Given("I want to write a step with precondition")
	public void i_want_to_write_a_step_with_precondition() {
	   System.out.println("inside step 1");
	}
	
	@Before(order=-1)
	@Given("some other precondition")
	public void some_other_precondition() {
		  System.out.println("inside step 2");
	}
	
   //@Before(order=0)
	@Before("@tag1")
	@When("I complete action")
	public void i_complete_action() {
		  System.out.println("inside step 3");
	}
	
	@AfterStep
	@When("some other action")
	public void some_other_action() {
		  System.out.println("inside step 4");
	}
	
	@After(order=0)
	@Then("I validate the outcomes")
	public void i_validate_the_outcomes() {
		  System.out.println("inside step 5");
	}
	
	@After(order=-1)
	@Then("check more outcomes")
	public void check_more_outcomes() {
		  System.out.println("inside step 6");
	}

	
}
