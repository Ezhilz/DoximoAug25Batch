package com.stepdefinition;

import org.base.BaseClassDemo;
import org.openqa.selenium.WebElement;
import org.pojo.LoginPagePOJOClass;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition extends BaseClassDemo {
	LoginPagePOJOClass l;
	@Given("User is on login page")
	public void user_is_on_login_page() {	   
	    
	}
	
	@When("User enters the username,password and click login button")
	public void user_enters_the_username_password_and_click_login_button() {
		l=new LoginPagePOJOClass();
		types(l.getTxtUser(),"Arun");
		types(l.getTxtPass(),"Arun@123");
		btnLogin(l.getBtn());
	    
	}
	
	@Then("User get successmessage")
	public void user_get_successmessage() {
	    System.out.println("Done......");
	}


}
