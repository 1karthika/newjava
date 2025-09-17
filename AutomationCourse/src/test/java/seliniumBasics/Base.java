package seliniumBasics;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class Base {
	public WebDriver driver;
	public void intialisebrowser()
	
	{
		driver=new ChromeDriver();//intialize web driver
		//driver=new FirefoxDriver();
		//driver=new EdgeDriver();
		
		driver.get("https://selenium.qabible.in/");
		driver.manage().window().maximize();
	}
public void closeBrowser()
{
	//driver.close();
	driver.quit();
}
	public static void main(String[] args) {
		Base b=new Base();
		b.intialisebrowser();
		b.closeBrowser();
		
		
		
		
		// TODO Auto-generated method stub

	}

}
