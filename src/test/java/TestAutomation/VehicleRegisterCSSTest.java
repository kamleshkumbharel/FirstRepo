package TestAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class VehicleRegisterCSSTest {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=null;
		driver=new ChromeDriver();
		driver.get("https://www.formsite.com/templates/registration-form-templates/vehicle-registration-form/");
		driver.manage().window().maximize();
		ElementUtility1 eu=new ElementUtility1(driver);
		//driver.switchTo().frame(2);
		//driver.switchTo().frame("main");
		By MainPage=By.cssSelector("img[title='Vehicle-Registration-Forms-and-Examples']");
		eu.doclick(MainPage);
		Thread.sleep(3000);
		driver.switchTo().frame("frame-one748593425");
		Thread.sleep(3000);
		

		//WebElement w=driver.findElement(By.xpath("//*[@name=\"RESULT_TextField-1\"]"));
		//driver.switchTo().frame(w);
		By ProposalTitle=By.cssSelector(".form_table input[id='RESULT_TextField-1']");
		eu.doSendKeys(ProposalTitle, "Title1");
		Thread.sleep(3000);
		By Date=By.cssSelector(".form_table input[id='RESULT_TextField-4']");
		eu.doSendKeys(Date, "11122025");
		Thread.sleep(3000);
		By Description=By.cssSelector(".form_table textarea[id='RESULT_TextArea-5']");
		eu.doSendKeys(Description, "This is vehicle registration form");
		Thread.sleep(3000);
		By ChooseFile=By.cssSelector(".form_table input[id='RESULT_FileUpload-6']");
		eu.doSendKeys(ChooseFile, "C:\\Users\\Kamlesh Kumbhare\\Downloads\\sample3.txt");
		Thread.sleep(3000);
		By FirstN=By.cssSelector(".form_table input[id='RESULT_TextField-8']");
		eu.doSendKeys(FirstN, "First Name");
		Thread.sleep(3000);
		By LastN=By.cssSelector(".form_table input[id='RESULT_TextField-9']");
		eu.doSendKeys(LastN, "Last Name");
		Thread.sleep(3000);
		By StreetA=By.cssSelector(".form_table input[id='RESULT_TextField-10']");
		eu.doSendKeys(StreetA, "Street Address A1234");
		Thread.sleep(3000);
		By City=By.cssSelector(".form_table input[id='RESULT_TextField-12']");
		eu.doSendKeys(City, "Ahmedabad");
		Thread.sleep(3000);
		By State=By.cssSelector(".form_table select[id='RESULT_RadioButton-13']");
		eu.doclick(State);
		Thread.sleep(3000);
		eu.DropdownSelectByIndex(State, 1);
		By Zip=By.cssSelector(".form_table input[id='RESULT_TextField-14']");
		eu.doSendKeys(Zip, "748596");
		Thread.sleep(3000);
		By Phone=By.cssSelector(".form_table input[id='RESULT_TextField-15']");
		eu.doSendKeys(Phone, "9212345678");
		Thread.sleep(3000);
		By EmailAdd=By.cssSelector(".form_table input[id='RESULT_TextField-16']");
		eu.doSendKeys(EmailAdd, "abctest@gmail.com");
		Thread.sleep(3000);
		By SubmitForm=By.cssSelector(".buttons_reverse>input[id='FSsubmit']");
		eu.doclick(SubmitForm);
	}

}
