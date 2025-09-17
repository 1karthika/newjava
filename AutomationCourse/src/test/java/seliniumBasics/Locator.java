package seliniumBasics;

import org.openqa.selenium.By;

public class Locator extends Base  {
	public void verifyLocator() {
	driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
	driver.findElement(By.id("button-one"));
	driver.findElement(By.className("btn btn-primary"));
	driver.findElement(By.tagName("button"));
	driver.findElement(By.linkText("simple form demo"));
	driver.findElement(By.partialLinkText("simple form"));
	driver.findElement(By.cssSelector("button[id='button-one']"));	
	

		
	}
	
	

	public static void main(String[] args) {
		Locator loc=new Locator();
		loc.intialisebrowser();
		loc.closeBrowser();
		
		
		
		
		// TODO Auto-generated method stub

	}

}
