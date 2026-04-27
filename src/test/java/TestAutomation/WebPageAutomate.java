package TestAutomation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class WebPageAutomate {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=null;
		driver=new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		driver.manage().window().maximize();
		ElementUtility1 eu=new ElementUtility1(driver);
		String Title=eu.getTitle();
		System.out.println(Title);     //Print Title
		String CurrentURL=eu.getCurrentURL();  
		System.out.println(CurrentURL);   //Print current url
		List <WebElement> HeadingTab=driver.findElements(By.xpath("//span[@class=\"e-n-menu-title-text\"]"));
		System.out.println(HeadingTab.size());   //Print size of Heading Tab
		for(WebElement e:HeadingTab)
			System.out.println(e.getText());  //Print Heading Tabs
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Verify logo
		WebElement Logo=driver.findElement(By.xpath("//img[@class=\"attachment-full size-full wp-image-27176\"]"));
		if(Logo.isDisplayed())
			System.out.println("Logo is displayed");
		else
			System.out.println("Logo is not displayed");
		
		//Tap on Search button, Type text and search
	
	By Search=By.xpath("//a[@class=\"elementor-icon\"]");
		eu.doclick(Search);
		
		By Searchbox=By.xpath("//*[@id=\"search-c7280ca\"]");
		eu.doSendKeys(Searchbox, "Automation Testing");
		By Searchbutton=By.xpath("//button[@type=\"submit\"]/span");
		eu.doclick(Searchbutton);
		
	//Move to subelements and click on any one option
		
		By Products=By.xpath("(//div[@class=\"e-n-menu-title-container\"])[1]");
		eu.moveToSubElement(Products);
		By ProPlans=By.xpath("(//div[@class=\"e-n-menu-title-container\"])[2]");
		eu.moveToSubElement(ProPlans);
		By Resources=By.xpath("(//div[@class=\"e-n-menu-title-container\"])[3]");
		eu.moveToSubElement(Resources);
		Thread.sleep(3000);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));

		By Tutorials=By.xpath("(//span[@class=\"elementor-icon\"]//*[local-name()='svg']//*[name()='path' and contains(@d,'M624 ')])[1]");
		WebElement TextT=driver.findElement(Tutorials);
		System.out.println(TextT.getText());
		
		//eu.moveToSubElement(Tutorials);
		Thread.sleep(5000);
		eu.doclick(Tutorials);
		
		//Fill dummy form, Click on download link
	
	By Email=By.xpath("//input[@title=\"Email\"]");
		eu.doSendKeys(Email, "test123@gmail.com");
		By Password=By.xpath("//input[@id=\"pass\"]");
		eu.doSendKeys(Password, "abc@123");
		
		By Company=By.xpath("(//input[@name=\"company\"])[1]");
		eu.doSendKeys(Company, "company name");
		
		By MobileNo=By.xpath("(//input[@name=\"mobile number\"])[1]");
		eu.doSendKeys(MobileNo, "8456912345");
		
		By Country=By.xpath("(//input[@type=\"text\"])[2]");
		eu.doSendKeys(Country, "India");
		
		By Submit=By.xpath("//button[text()=\"Submit\"]");
		eu.doclick(Submit);
		
		By Downloadlink=By.xpath("//a[text()=\"DownLoad Link\"]");
		eu.doclick(Downloadlink);
		eu.switchToCW();
		By SelectorsTab=By.xpath("//p[text()=\"XPath & Locators Plugin\"]");
		eu.doclick(SelectorsTab);
		driver.close();
	
		
		// Print list of username and click on checkbox
		List<WebElement> Username=driver.findElements(By.xpath("//td[@class='left']/a"));
		System.out.println(Username.size());
		for(WebElement e:Username)
			System.out.println(e.getText());
		List<WebElement> Checkbox=driver.findElements(By.xpath("//div[@data-id=\"29a5307\"]//input[@name=\"chkSelectRow[]\" and @type=\"checkbox\"]"));
		for(int i=0;i<Checkbox.size();i++)
		  	Checkbox.get(i).click();
		
		// Select option from dropdown
		
		List<WebElement> Dropdown1=driver.findElements(By.xpath("//select[@id=\"cars\"]"));
		for(WebElement e:Dropdown1)
			System.out.println(e.getText());
		By Dropdown=By.xpath("//select[@id=\"cars\"]");
		eu.DropdownSelectByIndex(Dropdown, 2);
		
		//Choose File
		By ChooseFile=By.xpath("//input[@id=\"myFile\"]");
		eu.doSendKeys(ChooseFile, "C:\\Users\\Kamlesh Kumbhare\\Downloads\\sample3.txt");
		
		//windowAlert
		By WindowAlert=By.xpath("//button[text()=\"Click To Open Window Alert\"]");
		eu.doclick(WindowAlert);
		Thread.sleep(2000);
		eu.AlertWindow(3);
	
		//iframe
		Thread.sleep(3000);
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id=\"coming google\"]")));
		Thread.sleep(5000);
		WebDriverWait wait1 = new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement element = wait1.until(
		    ExpectedConditions.elementToBeClickable(By.xpath("//div[@id=\"i6\"]"))
		);
		element.click();
		
		
		
		By Submit1=By.xpath("//span[text()=\"Submit\"]");
		eu.doclick(Submit1);
		
		By GoogleForm=By.xpath("//div[@id='i6' and @jscontroller=\"D8e5bc\"]");
		eu.doclick(GoogleForm);
		

	}

}
