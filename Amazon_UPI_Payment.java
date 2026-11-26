package web_based.Selenium_Start;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class Amazon_UPI_Payment {

	public static void main(String[] args) throws InterruptedException {
		
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		WebElement e1 = driver.findElement(By.xpath("//span[@id='nav-link-accountList-nav-line-1']"));
		Actions a1 = new Actions(driver);
		a1.moveToElement(e1).perform();
		
		driver.findElement(By.xpath("//a[@class='nav-action-signin-button']")).click();
		
		driver.findElement(By.xpath("//input[@id='ap_email_login']")).sendKeys("9738114635");
		driver.findElement(By.xpath("//input[@class='a-button-input']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Qwerty!2#");
		driver.findElement(By.xpath("//input[@class='a-button-input']")).click();
		
		driver.findElement(By.id("nav-cart-count-container")).click();
		driver.findElement(By.xpath("//input[@name='proceedToRetailCheckout']")).click();
		Thread.sleep(1000);
		
		WebElement e2 = driver.findElement(By.xpath("(//div[@class='a-box-inner']/div)[2]/child::div[4]/child::div"));
		e2.click();
		

	}

}
