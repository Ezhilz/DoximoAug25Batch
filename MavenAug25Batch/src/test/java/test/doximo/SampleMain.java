package test.doximo;

import org.openqa.selenium.WebElement;

public class SampleMain extends BaseClassDemo{

	public static void main(String[] args) {
		launchBrowser();
		maximizeWindow();
		loadUrl("https://www.facebook.com/");
		LoginPOJOClassDemo l=new LoginPOJOClassDemo();
		
		types(l.getTxtUser().get(0),"Arun");
		types(l.getTxtPass().get(0),"Arun@123");
		btnLogin(l.getBtn().get(0));
		
		quitBrowser();
		
	}

}
