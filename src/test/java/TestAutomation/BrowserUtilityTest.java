package TestAutomation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserUtilityTest {
	
	WebDriver driver;

	public WebDriver launchbrowser() {
		//WebDriver driver=new ChromeDriver();
		
				// ChromeDriver driver1=new ChromeDriver();
				
				String browser="Chrome";
			
				
				/*if(browser.equals("Chrome")) {
					driver=new ChromeDriver();
				}
				else if(browser.equals("Firefox")) {
					driver=new FirefoxDriver();
				}
				else if(browser.equals("Edge")) {
					driver=new EdgeDriver();
				}
				else {
					System.out.println("Invalid browser");
				}*/
				
				switch(browser) {
				
				case "Chrome":
					driver=new ChromeDriver();
					break;
					
				case "Firefox":
					driver=new FirefoxDriver();
					break;
					
				case "Edge":
					driver=new EdgeDriver();
					break;
					
				default:
					System.out.println("Invalid browser");
				}
				return driver;
		}
			
			public void windowhandle() {
				driver.manage().window().maximize();
			}
			
			public void getURL(String url) {
				driver.get(url);
			}
			public String getCurrentURL() {
				return driver.getCurrentUrl();
				
			}
			
			public String getTitle() {
				return driver.getTitle();
			}
			
			public void QuitBrowser() {
				driver.quit();

	}

}
