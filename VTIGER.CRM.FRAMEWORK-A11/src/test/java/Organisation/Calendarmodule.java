package Organisation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calendarmodule {
	public static void main(String[] args) throws InterruptedException {
	    
	    
	        
	      // 1. Open Browser
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        // 2. Open Vtiger Login Page
	        driver.get("http://localhost:8888/"); 

	        // 3. Login
	        driver.findElement(By.name("user_name")).sendKeys("admin");
	        driver.findElement(By.name("user_password")).sendKeys("manager");
	        driver.findElement(By.id("submitButton")).click();

	        // 4. Go to Calendar
	        driver.findElement(By.linkText("Calendar")).click();

	        // 5. Click on Add button to create event
	        driver.findElement(By.xpath("//input[@value='Add']")).click();

	        // 6. Enter Subject = Meeting
	        WebElement subject = driver.findElement(By.name("subject"));
	        subject.sendKeys("Meeting");

	        // 7. Enter Start Date
	        WebElement startDate = driver.findElement(By.name("date_start"));
	        startDate.clear();
	        startDate.sendKeys("2025-08-28");

	        // 8. Enter End Date
	        WebElement endDate = driver.findElement(By.name("due_date"));
	        endDate.clear();
	        endDate.sendKeys("2025-08-28");

	        // 9. Save the Event
	        driver.findElement(By.xpath("//input[@value='Save']")).click();

	        // 10. Wait and close browser
	        Thread.sleep(3000);
	        driver.quit();
	}
}