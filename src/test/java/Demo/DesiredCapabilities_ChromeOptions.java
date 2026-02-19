package Demo;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.HasCapabilities;
import org.openqa.selenium.WebDriver;

public class DesiredCapabilities_ChromeOptions 
{
	@Test
	public void localCapabilities_modernOptions_demo()
	{
		ChromeOptions options = new ChromeOptions();
		

        options.addArguments("--start-maximized");      // open maximized
       // options.addArguments("--incognito");            // private mode
        // options.addArguments("--headless=new");      // headless (no UI)
  //      options.addArguments("--disable-notifications");// block web notifications
       options.addArguments("--disable-infobars");     // hide "Chrome is being controlled..." banner
//        options.addArguments("--lang=en-US"); 

		
		options.setAcceptInsecureCerts(true);
		
		WebDriver driver = new ChromeDriver(options);
		
		try
		{
			driver.get("https://the-internet.herokuapp.com/");
			
			Capabilities caps = ((HasCapabilities)driver).getCapabilities();
			System.out.println("Browser: "+caps.getBrowserName());
			System.out.println("Browser Version: "+caps.getBrowserVersion());
			System.out.println("Platform: "+caps.getPlatformName());
			
			System.out.println("Page load: "+caps.getCapability("pageLoadStrategy"));
			System.out.println("window: "+caps.getCapability("setWindowRect"));
			System.out.println("---: "+caps.getCapability("strictFileInteractability"));
			
			
			
		} finally {
			driver.quit();
		}
		
	}

}
