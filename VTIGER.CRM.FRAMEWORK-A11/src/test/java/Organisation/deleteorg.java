package Organisation;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class deleteorg {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		// Login Application.
		driver.get("http://localhost:8888/");
		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("manager");
		driver.findElement(By.id("submitButton")).click();
		// Go To Organizations module.
		driver.findElement(By.partialLinkText("Organizations")).click();
		WebElement Search = driver.findElement(By.name("search_field"));
		// Select Search field
		Select SelSearch = new Select(Search);
		SelSearch.selectByIndex(1);
		// Search the org which you want to delete.
		driver.findElement(By.name("search_text")).sendKeys("Qspiders");
		// Delete the org.
		driver.findElement(By.xpath("//a[text()='del']")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.alertIsPresent());
		Alert alert = driver.switchTo().alert();
		alert.accept();

		Thread.sleep(2000);

		driver.quit();

	}

}
