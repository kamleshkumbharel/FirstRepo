package TestNewG;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class FlipkartProduct {

	WebDriver driver;
	
	@BeforeClass
	public void OpenURL() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.flipkart.com/");
	}
	
	@Test(priority=1)
	public void ProductSearch() {
		driver.findElement(By.xpath("(//input[@type=\"text\"])[1]")).sendKeys("Mobiles",Keys.ENTER);
	}
	
	@Test(priority=2)
	public void ChangeRange() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebElement r=driver.findElement(By.xpath("(//select[@class=\"hbnjE2\"])[1]"));
		r.click();
		//driver.findElement(By.xpath("(//option[text()=\"₹15000\"])[1]")).click();
		Select s=new Select(r);
		s.selectByIndex(3);
		
		
	}
	
	@Test(priority=3)
	public void SelectProduct() throws InterruptedException {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//div[text()=\"MOTOROLA Edge 60 Fusion 5G (PANTONE Mykonos Blue, 256 GB)\"]")).click();
		//Thread.sleep(3000);
		
	}
	
	@Test(priority=4)
	public void AddToCart() throws InterruptedException {
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Set<String> handle=driver.getWindowHandles();
		Iterator<String> i=handle.iterator();
		String pt=i.next();
		String ct=i.next();
		driver.switchTo().window(ct);
		String s=driver.getCurrentUrl();
		System.out.println(s);
		Thread.sleep(5000);

		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		 WebElement AddCart=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[local-name()='svg']//*[name()='path' and contains(@d,\"M4.5249\")]")));
				 AddCart.click();
		
	}
	
	@Test(priority=5)
	public void VerifyProduct() {
		driver.findElement(By.xpath("//span[text()=\"Cart\"]")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//span[text()=\"Place Order\"]")).isDisplayed());
	}
	
	@AfterClass
	public void CloseWindow() {
		driver.quit();
	}
	
}
