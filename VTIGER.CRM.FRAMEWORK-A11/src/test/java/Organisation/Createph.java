package Organisation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Createph {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("http://localhost:8888/");
//		Login
		WebElement username = driver.findElement(By.name("user_name"));
		WebElement password = driver.findElement(By.name("user_password"));

		username.sendKeys("admin");
		password.sendKeys("manager");

		driver.findElement(By.id("submitButton")).click();

		// Create Organization
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.cssSelector("img[title='Create Organization...']")).click();

		String orgName = "qspiders_" + (int) (Math.random() * 9999);
		WebElement orgField = driver.findElement(By.name("accountname"));
		orgField.sendKeys(orgName);

		WebElement webname = driver.findElement(By.name("website"));
		webname.sendKeys("https://qspiders.com/");

		WebElement sicfield = driver.findElement(By.id("siccode"));
		sicfield.sendKeys("985632699");

		WebElement phfield = driver.findElement(By.id("phone"));
		phfield.sendKeys("985632699");

		WebElement ratingDD = driver.findElement(By.name("rating"));
		Select selRating = new Select(ratingDD);
		selRating.selectByIndex(2);

		WebElement typeDD = driver.findElement(By.name("accounttype"));
		Select seltype = new Select(typeDD);
		seltype.selectByIndex(3);

	}
}
