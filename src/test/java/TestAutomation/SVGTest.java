package TestAutomation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class SVGTest {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=null;
		driver=new ChromeDriver();
		driver.get("https://petdiseasealerts.org/forecast-map#/");
		driver.manage().window().maximize();
		//driver.switchTo().frame("map-instance-16051");
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id,\"map-instance\")]")));
		Thread.sleep(3000);
		//By country=By.xpath("//*[local-name()='svg']//*[name()='g' ]//*[name()='path' and @name=\"Georgia\"]");
		
		List<WebElement> countries=driver.findElements(By.xpath("//*[local-name()='svg']//*[name()='g']//*[name()='path']"));
		for(WebElement e:countries)
			System.out.println(e.getAttribute("name"));
		//WebElement e=driver.findElement(By.xpath("//*[local-name()='svg']//*[name()='g' ]//*[name()='path' and @name=\"Georgia\"]"));
		//System.out.println(e.getAttribute("name"));
		
		ElementUtility1 eu=new ElementUtility1(driver);
		By Georgia=By.xpath("//*[local-name()='svg']//*[name()='g' ]//*[name()='path' and @name=\"Georgia\"]");
		eu.doclick(Georgia);
		
		Thread.sleep(3000);
		
	//	driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id,\"map-instance\")]")));
		
		List<WebElement> regions=driver.findElements(By.xpath("//*[local-name()='svg']//*[name()='g' and @id=\"georgia\"]//*[name()='path' and @class=\"child\"]"));
		for(WebElement r:regions)
			System.out.println(r.getAttribute("name"));
		
		Thread.sleep(3000);
		
		By County=By.xpath("//*[local-name()='svg']//*[name()='g' and @id=\"georgia\"]//*[name()='path' and @name=\"Houston County\"]");
		eu.doclick(County);
		Thread.sleep(3000);
		By ParasitesTab=By.xpath("//a[text()=\"Intestinal Parasites\"]");
		eu.moveToSubElement(ParasitesTab);
		Thread.sleep(3000);
		By GiardiaTab=By.xpath("//a[text()=\"Giardia\"]");
		eu.moveToSubElement(GiardiaTab);
		Thread.sleep(3000);
		By DogTab=By.xpath("//a[text()=\"Dog\"]");
		eu.moveToSubElement(DogTab);
		Thread.sleep(3000);
		By DogClick=By.xpath("//*[name()='li']//*[name()='a' and @id=\"undefined-mobile--1\"]//span[text()=\"Dog\"]");
		eu.doclick(DogClick);
		Thread.sleep(3000);
		
		driver.switchTo().defaultContent();
		Thread.sleep(3000);
		
		
		By SignUp=By.xpath("//a[text()=\"Sign up\"]");
		eu.doclick(SignUp);
		Thread.sleep(3000);
		By Email=By.xpath("//*[@id=\"user\"]");
		eu.doSendKeys(Email, "test@gmail.com");
		Thread.sleep(3000);
		By Password=By.xpath("//*[@id=\"pass\"]");
		eu.doSendKeys(Password, "pass@123");
		Thread.sleep(3000);
		By Confpass=By.xpath("//*[@id=\"cpass\"]");
		eu.doSendKeys(Confpass, "pass@123");
		Thread.sleep(3000);
		By Firstname=By.xpath("//*[@id=\"firstName\"]");
		eu.doSendKeys(Firstname, "test");
		Thread.sleep(3000);
		By Lastname=By.xpath("//*[@id=\"lastName\"]");
		eu.doSendKeys(Lastname, "1234");
		Thread.sleep(3000);
		By Phone=By.xpath("//*[@id=\"phone\"]");
		eu.doSendKeys(Phone, "9787675747");
		Thread.sleep(3000);
		By UserType=By.xpath("//*[@id=\"user-type\"]");
		eu.doclick(UserType);
		Thread.sleep(3000);
		eu.DropdownSelectByIndex(UserType, 1);
		Thread.sleep(3000);
		By Agree=By.xpath("//*[@id=\"accept-tou\"]");
		eu.doclick(Agree);
		Thread.sleep(3000);
		By SignUpButton=By.xpath("//button[text()=\"Sign Up\"]");
		eu.doclick(SignUpButton);

	}

}
