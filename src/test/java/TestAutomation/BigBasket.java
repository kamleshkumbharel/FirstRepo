package TestAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class BigBasket {

	//static WebDriver driver=null;
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=null;
		driver=new ChromeDriver();
		driver.get("https://www.bigbasket.com/");
		driver.manage().window().maximize();
		ElementUtility1 eu=new ElementUtility1(driver);
		
		By Category=By.id("headlessui-menu-button-:Ramkj6:");
		eu.doclick(Category);
		Thread.sleep(3000);
		By Fashion=By.xpath("//*[@id=\"headlessui-menu-items-:Rimkj6:\"]/nav/ul[1]/li[2]/a");
		eu.moveToSubElement(Fashion);
		Thread.sleep(3000);
		By food1=By.xpath("//*[@id=\"headlessui-menu-items-:Rimkj6:\"]/nav/ul[1]/li[3]/a");
		eu.moveToSubElement(food1);
		Thread.sleep(3000);
		By burger=By.xpath("//a[text()=\"Burgers & Sandwiches\"]");
		eu.moveToSubElement(burger);
		Thread.sleep(3000);
		By Sandwich=By.xpath("//a[text()=\"Sandwiches & Subs\"]");
		eu.doclick(Sandwich);
		/*WebDriver driver=null;
		BrowserUtility bu=new BrowserUtility();
		driver=bu.launchbrowser();
		ElementUtility eu=new ElementUtility(driver);
		String URL="https://www.bigbasket.com/";
		bu.getURL(URL);
		bu.windowhandle();
		Thread.sleep(3000);
		By Category=By.id("headlessui-menu-button-:Ramkj6:");
		eu.doclick(Category);
		
		WebElement Fashion=driver.findElement(By.xpath("//*[@id=\"headlessui-menu-items-:Rimkj6:\"]/nav/ul[1]/li[2]/a"));
	
		Actions F=new Actions(driver);
		F.moveToElement(Fashion).build().perform();
		Thread.sleep(3000);
		
		WebElement food1=driver.findElement(By.xpath("//*[@id=\"headlessui-menu-items-:Rimkj6:\"]/nav/ul[1]/li[3]/a"));
		F.moveToElement(food1).build().perform();
		Thread.sleep(3000);
		WebElement burger=driver.findElement(By.xpath("//a[text()=\"Burgers & Sandwiches\"]"));
		F.moveToElement(burger).build().perform();
		Thread.sleep(3000);
		WebElement Sandwich=driver.findElement(By.xpath("//a[text()=\"Sandwiches & Subs\"]"));
		Sandwich.click();*/
		
	
	
		
		/*getElement(Category).click();
		Thread.sleep(3000);
		moveToSubElement(Fashion);
		Thread.sleep(3000);
		moveToSubElement(food1);
		Thread.sleep(3000);
		moveToSubElement(burger);
		Thread.sleep(3000);
		getElement(Sandwich).click();
		Thread.sleep(3000);
		
		
		public static WebElement getElement(By locator) {
			return driver.findElement(locator);
	}
		public static void moveToSubElement(By locator) {
			Actions ac=new Actions(driver);
			ac.moveToElement(getElement(locator)).build().perform();
		}*/

	}

}
