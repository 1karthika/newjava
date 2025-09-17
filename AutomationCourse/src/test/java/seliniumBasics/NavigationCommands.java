package seliniumBasics;

public class NavigationCommands extends Base {
	
		public void navigateCommands()
		{
			driver.navigate().to("https://www.amazon.in/");
			driver.navigate().back();
			driver.navigate().forward();
			driver.navigate().refresh();
		}

		public static void main(String[] args) {
			NavigationCommands navigationcommands = new NavigationCommands();
			navigationcommands.intialisebrowser();
			navigationcommands.navigateCommands();
			navigationcommands.closeBrowser();
			
		}

	}	
	
	
	

	
