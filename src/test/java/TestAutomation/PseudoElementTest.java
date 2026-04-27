package TestAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PseudoElementTest {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		driver.manage().window().maximize();
		JavascriptExecutor js= (JavascriptExecutor)driver;
		String star =(String) js.executeScript("return window.getComputedStyle(document.querySelector(\"label[for='input-firstname']\"),'::before').getPropertyValue('content')");
		System.out.println(star);
		driver.findElement(By.id("input-firstname")).sendKeys("Test");
		String value1=driver.findElement(By.id("input-firstname")).getAttribute("value");
		if(star.contains("*")) {
			System.out.println("* found");
			System.out.println(value1);
			if(value1.equals("")) {
				System.out.println("You should enter the data");
			}else {
				System.out.println("Data already entered");

			}
		}
		
		String star1 =(String) js.executeScript("return window.getComputedStyle(document.querySelector(\"label[for='input-lastname']\"),'::before').getPropertyValue('content')");
		System.out.println(star1);
		//driver.findElement(By.id("input-lastname")).sendKeys("last name");
		String lastname=driver.findElement(By.id("input-lastname")).getAttribute("value");
		if(star1.contains("*") && lastname.equals(""))
			System.out.println("You should enter the data for lastname");
		else
			System.out.println("Data already entered for lastname");
		
		String star2 =(String) js.executeScript("return window.getComputedStyle(document.querySelector(\"label[for='input-email']\"),'::before').getPropertyValue('content')");
		System.out.println(star2);
		//driver.findElement(By.id("input-email")).sendKeys("test@gmail.com");
		String Email=driver.findElement(By.id("input-lastname")).getAttribute("value");
		if(star2.contains("*") && Email.equals(""))
			System.out.println("You should enter the data for email");
		else
			System.out.println("Data already entered for email");
		
		String star3 =(String) js.executeScript("return window.getComputedStyle(document.querySelector(\"label[for='input-telephone']\"),'::before').getPropertyValue('content')");
		System.out.println(star3);
		driver.findElement(By.id("input-telephone")).sendKeys("912345678");
		String telephone=driver.findElement(By.id("input-telephone")).getAttribute("value");
		if(star3.contains("*") && telephone.equals(""))
			System.out.println("You should enter the data for telephone");
		else
			System.out.println("Data already entered for telephone");

	}

}
