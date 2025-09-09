package Pompage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import ObjectReository.java.LoginPage;

public class Fbloginpg {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("https://www.facebook.com/");

		LoginPage lp = new LoginPage(driver);
		lp.getUn().sendKeys("afi123");
		lp.getPwd().sendKeys("123");
		lp.getLogbtn().click();

		Thread.sleep(2000);
		driver.quit();
	}

}
