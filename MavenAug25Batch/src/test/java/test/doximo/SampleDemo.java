package test.doximo;

import java.util.Date;

import org.jspecify.annotations.Nullable;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SampleDemo {
	public static WebDriver driver;
	@BeforeClass
	public static void launch() {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.manage().window().maximize();		
	}	
	
	@Test
	public void tc1() {
		driver.get("https://www.facebook.com/");
		WebElement txtUser = driver.findElement(By.id("email"));
		txtUser.sendKeys("Arun");			
		WebElement txtPass = driver.findElement(By.id("pass"));
		txtPass.sendKeys("Arun@123");		
		String pass = txtPass.getAttribute("value");
		Assert.assertEquals("Verify password","Arun@123",pass);
		
		driver.findElement(By.name("login")).click();
		
		
		String title = driver.getTitle();
		//System.out.println(title);
		boolean b = title.contains("amazon");
		Assert.assertTrue("Verify title", b);
		
	}

}
