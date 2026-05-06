package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class Alert extends Base{
  @Test
  public void simplealert() {
	  driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
	  WebElement alert=driver.findElement(By.xpath("//button[@class='btn btn-success']"));
		alert.click();
		driver.switchTo().alert().accept();
	}
  @Test
	public void confirmationAlert()
	{
		driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
		WebElement alerts=driver.findElement(By.xpath("//button[@onclick='jsConfirm()']"));
		alerts.click();
		driver.switchTo().alert().accept();
		driver.switchTo().alert().dismiss();
	}
  @Test
public void alertPrompt()
{
	driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
	WebElement prompt=driver.findElement(By.xpath("//button[@class='btn btn-danger']"));
	prompt.click();
	driver.switchTo().alert().sendKeys("alert");
	driver.switchTo().alert().accept();
  }
}
