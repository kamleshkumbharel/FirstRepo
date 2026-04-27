package TestAutomation;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertTest {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement StartAlert=driver.findElement(By.xpath("//button[text()=\"Simple Alert\"]"));
		StartAlert.click();
		Alert a=driver.switchTo().alert();
		System.out.println(a.getText());	
		a.accept();
		WebElement ConfirmationAlert=driver.findElement(By.xpath("//button[text()=\"Confirmation Alert\"]"));
		ConfirmationAlert.click();
		System.out.println(a.getText());
		a.dismiss();
		WebElement PromptAlert=driver.findElement(By.xpath("//button[text()=\"Prompt Alert\"]"));
		PromptAlert.click();
		System.out.println(a.getText());
	//	a.sendKeys(Keys.chord(Keys.CONTROL,"A"));
		a.sendKeys(Keys.chord(Keys.DELETE));
		a.sendKeys("Kamlesh");
	//	a.dismiss();

	}

}
