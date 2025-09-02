package Organisation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class calendrToDo {
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		// 1. Open Vtiger
		driver.get("http://localhost:8888/"); // apna URL daalo

		// 2. Login
		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("manager");
		driver.findElement(By.id("submitButton")).click();

		// 3. Go to Calendar
		driver.findElement(By.linkText("Calendar")).click();

		// 4. Click on "Add" to create To Do
		driver.findElement(By.xpath("//input[@value='Add']")).click();

		// 5. Switch to To Do tab
		driver.findElement(By.linkText("To Do")).click();

		// 6. Enter Subject (To Do title)
		WebElement subject = driver.findElement(By.name("subject"));
		subject.sendKeys("Meeting To Do");

		// 7. Enter Start Date
		WebElement startDate = driver.findElement(By.name("date_start"));
		startDate.clear();
		startDate.sendKeys("2025-08-27");

		// 8. Enter Due Date
		WebElement dueDate = driver.findElement(By.name("due_date"));
		dueDate.clear();
		dueDate.sendKeys("2025-08-27");

		// 9. Select Status (Dropdown)
		WebElement status = driver.findElement(By.name("taskstatus"));
		status.sendKeys("Not Started"); // ya "Completed"

		// 10. Select Priority (Dropdown)
		WebElement priority = driver.findElement(By.name("taskpriority"));
		priority.sendKeys("High");

		// 11. Save To Do
		driver.findElement(By.xpath("//input[@value='Save']")).click();

		driver.quit();
	}
}
