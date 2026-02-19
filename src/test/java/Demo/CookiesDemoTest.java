package Demo;

import java.time.Duration;
import java.util.Date;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CookiesDemoTest 
{
	private WebDriver driver;
	
	@BeforeMethod
	public void setUp()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		
	}
	
	@Test
	public void addAndDeleteCookies_demo()
	{
		driver.get("https://the-internet.herokuapp.com/");
		
		//add cookie
		Cookie myCookie = new Cookie("trainerCookie", "Mohan123");
		driver.manage().addCookie(myCookie);
		
		//verify cookie is added
		
	Cookie fetched = driver.manage().getCookieNamed("trainerCookie");
	Assert.assertNotNull(fetched, "Cookie was NOT added!");
	Assert.assertEquals(fetched.getValue(),"Mohan123","Cookie value mismatch!");
	
	System.out.println("Added Cookie: "+fetched);
	
	//print all cookies
	Set<Cookie> all = driver.manage().getCookies();
	System.out.println("Total cookies now: "+all.size());
	for(Cookie c : all)
	{
		System.out.println("Cookie -> "+c.getName()+" = "+c.getValue());
	}
	
	//delete cookie by name
 driver.manage().deleteCookieNamed("trainerCookie");
	
	Cookie afterDelete = driver.manage().getCookieNamed("trainerCookie");
	Assert.assertNull(afterDelete, "Cookie was NOT deleted!");
	
	System.out.println("Deleted cookie trainercookie");
	
	//Delete all cookies
	driver.manage().deleteAllCookies();
	
	Assert.assertEquals(driver.manage().getCookies().size(),0,"All cookies were NOT deleted!");
	System.out.println("Deleted all cookies");
	
	
	
	
	 
	 Cookie myyCookie = new Cookie.Builder("testCookie", "ABC123")
     .domain("example.com")
     .path("/")
     .isSecure(true)
     .expiresOn(new Date(System.currentTimeMillis() + 86400000)) // Expire in 1 day
     .build();

     //Print cookie values
     System.out.println("Cookie Name   : " + myyCookie.getName());
     System.out.println("Cookie Value  : " + myyCookie.getValue());   // getValue()
     System.out.println("Is Secure?    : " + myyCookie.isSecure());   // isSecure()
     System.out.println("Expiry Date   : " + myyCookie.getExpiry()); 

	}

}
