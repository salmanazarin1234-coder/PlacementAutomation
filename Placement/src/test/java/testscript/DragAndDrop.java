package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class DragAndDrop extends Base{
	@Test
	public void dargAndDrop() {
  driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
	WebElement drag=driver.findElement(By.xpath("//span[text()='Draggable n°1']"));
	WebElement dragbox=driver.findElement(By.xpath("//div[@id='mydropzone']"));
	Actions action=new Actions(driver);
	action.doubleClick(drag).perform();
	
}
	@Test
  public void rightclickMethod() {
	  driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
		WebElement click=driver.findElement(By.xpath("//span[text()='Draggable n°4']"));
		Actions action=new Actions(driver);
		action.contextClick().perform();
  }
}
