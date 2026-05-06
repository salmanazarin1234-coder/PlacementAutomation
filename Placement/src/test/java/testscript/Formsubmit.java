package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class Formsubmit extends Base{
  @Test
  public void formSubmit() {
		driver.navigate().to("https://selenium.qabible.in/form-submit.php");
		WebElement firstname = driver.findElement(By.xpath("//input[@id='validationCustom01']"));
		firstname.sendKeys("salma");
		WebElement lastname = driver.findElement(By.xpath("//input[@id='validationCustom02']"));
		lastname.sendKeys("Nazarin");
		WebElement username = driver.findElement(By.xpath("//input[@id='validationCustomUsername']"));
		username.sendKeys("shajin");
		WebElement city = driver.findElement(By.xpath("//input[@id='validationCustom03']"));
		city.sendKeys("Trivandrum");
		WebElement state = driver.findElement(By.xpath("//input[@id='validationCustom04']"));
		state.sendKeys("Kerala");
		WebElement zip = driver.findElement(By.xpath("//input[@id='validationCustom05']"));
		zip.sendKeys("695020");
		WebElement check = driver.findElement(By.xpath("//input[@id='invalidCheck']"));
		if (check.isSelected()) {
			System.out.println("Checkbox already selected");
		} else {
			check.click();
			System.out.println("Checkbox selected now");
		}
		WebElement submit = driver.findElement(By.xpath("//button[text()='Submit form']"));
		submit.click();
	}

}
  
