package TestAutomation;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ElementUtility1 {
WebDriver driver;
	
	public ElementUtility1(WebDriver driver) {
		this.driver=driver;
	}
	
	public WebElement getElement(By locator) {
		return driver.findElement(locator);
		// WebElement Email=driver.findElement(By.id("email"));
	}
	
	public List<WebElement> getElements(By locator){
		return driver.findElements(locator);
	}
	// By locator + generic function + dosendkeys
	
	public void doSendKeys(By locator, String value) {
		getElement(locator).sendKeys(value);
	}
 
	public void doclick(By locator) {
		getElement(locator).click();
	}
	public void dogetText(By locator) {
		getElement(locator).getText();
	}
	/*public WebDriver dogetText(By locator) {
		getElement(locator).getText();
		return driver;
	}*/
	public String getTitle() {
		return driver.getTitle();
	}
	
	public String getCurrentURL() {
		return driver.getCurrentUrl();
	}
	
	public void DropdownSelectByText(By locator,String value) {
		Select S=new Select(getElement(locator));
		S.selectByVisibleText(value);
		
	}
	public void DropdownSelectByIndex(By locator,int index) {
		Select S=new Select(getElement(locator));
		S.selectByIndex(index);
		
	}
	public void DropdownSelectByValue(By locator,String value) {
		Select S=new Select(getElement(locator));
		S.selectByValue(value);
		
	}
	public void moveToSubElement(By locator) {
		Actions ac=new Actions(driver);
		ac.moveToElement(getElement(locator)).build().perform();
}
	public void switchToCW() {
		Set<String> handle=driver.getWindowHandles();
		Iterator<String> i=handle.iterator();
		String pw=i.next();
		String cw=i.next();
		driver.switchTo().window(cw);
	}
	
	public void switchToPW() {
		Set<String> handle=driver.getWindowHandles();
		Iterator<String> i=handle.iterator();
		String pw=i.next();
		driver.switchTo().window(pw);
	
	}
	
	public void AlertWindow(int time) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(time));
		Alert a=wait.until(ExpectedConditions.alertIsPresent());
		System.out.println(a.getText());
		a.accept();
		
	}
	
	public void doclickwait(By locator) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    WebElement element = wait.until(
	        ExpectedConditions.elementToBeClickable(locator)
	    );
	    element.click();
	}
}
