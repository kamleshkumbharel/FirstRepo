package TestAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;



public class DropDownTest {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=null;
		driver=new ChromeDriver();
		ElementUtility1 eu=new ElementUtility1(driver);
		String URL="https://naveenautomationlabs.com/opencart/index.php?route=account/login";
		
		driver.get(URL);
		driver.manage().window().maximize();
		
		
		By MailAddress=By.id("input-email");
		eu.doSendKeys(MailAddress, "testautomation@gmail.com");
		By Pswd=By.id("input-password");
		eu.doSendKeys(Pswd, "test@123");
		WebElement Loginbutton=driver.findElement(By.xpath("//*[@id=\'content\']/div/div[2]/div/form/input"));
		Loginbutton.click();
		Thread.sleep(5000);
		By addressBook = By.linkText("Address Book");
		eu.doclick(addressBook);
		By newaddress = By.xpath("//*[@id=\"content\"]/div/div[2]/a");
		eu.doclick(newaddress);
		Thread.sleep(3000);
		By InputFirst=By.id("input-firstname");
		eu.doSendKeys(InputFirst, "test");
		By InputLast=By.id("input-lastname");
		eu.doSendKeys(InputLast, "register");
		By Company=By.id("input-company");
		eu.doSendKeys(Company, "xyz pvt ltd");
		By Address1=By.id("input-address-1");
		eu.doSendKeys(Address1, "Ahmedabad road");
		By Address2=By.id("input-address-2");
		eu.doSendKeys(Address2, "Gujarat");
		By City=By.id("input-city");
		eu.doSendKeys(City, "Ahmedabad");
		By PostCode=By.id("input-postcode");
		eu.doSendKeys(PostCode, "382405");
		Thread.sleep(3000);
		WebElement w=driver.findElement(By.xpath("//*[@id=\"input-country\"]"));
		w.click();
		Thread.sleep(3000);
		//List<WebElement> list=driver.findElements(By.xpath("//*[@id=\"input-country\"]/option"));
		Select s=new Select(w);
		s.selectByIndex(3);
		Thread.sleep(3000);
		
		WebElement w1=driver.findElement(By.xpath("//*[@id=\"input-zone\"]"));
		w1.click();
		Select s1=new Select(w1);
		s1.selectByIndex(4);
		
		WebElement ContinueB=driver.findElement(By.xpath("//*[@id=\"content\"]/form/div/div[2]/input"));
		ContinueB.click();
	
		
			/*System.out.println(list.size());

		for(WebElement e:list)
			System.out.println(e.getText());*/
		//System.out.println(e.size());
		//System.out.println(e);
		//Select s=new Select();
		//eu.doclick(By.xpath("//*[@id=\"input-country\"]"));
		
		

		/*By AddressBook=By.xpath("//*[@id=\\\"column-right\\\"]/div/a[4]");
		/*eu.doclick(AddressBook);
		/*WebElement AddressBook=driver.findElement(By.xpath("//*[@id=\"column-right\"]/div/a[4]"));
		AddressBook.click();*/

	}

}
