package TestNewG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestNGExample {
	WebDriver driver;
	
	@Test(priority=1)
	public void OpenURL() {
		 driver=new ChromeDriver();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		  driver.manage().window().maximize();
	}
	
	@Test(priority=2)
	public void VerifyLogo() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		boolean logo=driver.findElement(By.xpath("//img[@alt=\"company-branding\"]")).isDisplayed();
		  if(logo) {
			  System.out.println("Logo is present");		  
		  }
		  else {
			  System.out.println("Logo is not present");
		  }
	}

}
