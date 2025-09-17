package seliniumBasics;

public class BrowserCommands extends Base {
		public void verifyCommands()
		{
			String title = driver.getTitle();
			System.out.println(title);
			String url = driver.getCurrentUrl();
			System.out.println(url);
			String source = driver.getPageSource();
			System.out.println(source);
		}

		public static void main(String[] args) {
			BrowserCommands browsercommands = new BrowserCommands();
			browsercommands.intialisebrowser();
			browsercommands.verifyCommands();
			browsercommands.closeBrowser();
			
			

		}

	}
	
	
	
	
