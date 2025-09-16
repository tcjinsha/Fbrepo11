package pkg;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Abcd {
ChromeDriver driver;
@Test
public void testurl()
{
	driver=new ChromeDriver();
	driver.get("https://www.facebook.com");
}
}
