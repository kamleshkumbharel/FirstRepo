package TestAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDomeRootTest {
	static WebDriver driver=null;
	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		/*SearchContext sc=driver.findElement(By.cssSelector(".jackPart")).getShadowRoot();
		sc.findElement(By.cssSelector("#kils")).sendKeys("Text");
		Thread.sleep(3000);
		SearchContext sc1=sc.findElement(By.cssSelector("#app2")).getShadowRoot();
		sc1.findElement(By.cssSelector("#pizza")).sendKeys("Pizza");
		Thread.sleep(3000);
		SearchContext sc2=driver.findElement(By.cssSelector("#userPass")).getShadowRoot();
		sc2.findElement(By.cssSelector("#pwd")).sendKeys("pwd");*/
		
		SearchContext sc = driver.findElement(By.cssSelector(".jackPart")).getShadowRoot();
        sendKeysInShadowDom(sc, "#kils", "Text");

        SearchContext sc1 = sc.findElement(By.cssSelector("#app2")).getShadowRoot();
        sendKeysInShadowDom(sc1, "#pizza", "Pizza");

        SearchContext sc2 = driver.findElement(By.cssSelector("#userPass")).getShadowRoot();
        sendKeysInShadowDom(sc2, "#pwd", "pwd");

	}
	 public static void sendKeysInShadowDom(SearchContext context, String css, String value) {
	        context.findElement(By.cssSelector(css)).sendKeys(value);
	    }
}
