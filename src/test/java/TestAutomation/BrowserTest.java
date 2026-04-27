package TestAutomation;

//Assignment 1 launch browser using switch case and compare URL

public class BrowserTest {

	public static void main(String[] args) throws InterruptedException {
		BrowserUtilityTest b=new BrowserUtilityTest();
		b.launchbrowser();
		b.windowhandle();
		String url="https://www.facebook.com/";
		b.getURL(url);
	
		System.out.println(url);
		String ActualTitle=b.getTitle();
		System.out.println(ActualTitle);
		String ExpectedTitle="Facebook – log in or sign up";
		if(ActualTitle.equals(ExpectedTitle))
			System.out.println("Pass");
		else
			System.out.println("Fail");
		String currenturl=b.getCurrentURL();
		System.out.println("currentURL is:" +currenturl);
		if(currenturl.equals(url)) {
			System.out.println("URL is correct");
		}
		else {
			System.out.println("URL is not correct");
		}
		
		Thread.sleep(5000);
		b.QuitBrowser();

	}

}
