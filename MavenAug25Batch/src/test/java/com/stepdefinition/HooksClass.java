package com.stepdefinition;

import org.base.BaseClassDemo;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class HooksClass extends BaseClassDemo {
	
	@Before
	public void beforeExecution() {
		launchBrowser();
		maximizeWindow();
		loadUrl("https://www.facebook.com/");
	}
	
	@After
	public void afterExecution() {
		quitBrowser();
	}

}
