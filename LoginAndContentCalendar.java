package Digibility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginAndContentCalendar {
	WebDriver driver;

	@BeforeMethod
	public void BroswerData() {
		driver = new EdgeDriver();
		driver.get("https://testapp.digibility.ai/login");

		driver.manage().window().maximize();
	}

	@Test
	public void LoginData() throws InterruptedException {
		WebElement EmailField = driver.findElement(By.xpath("//*[@id=\"email\"]"));
		EmailField.sendKeys("vaishnavigadge53@gmail.com");

		Thread.sleep(3000);

		WebElement PasswordField = driver.findElement(By.xpath("//*[@id=\"password\"]"));
		PasswordField.sendKeys("Vaish20@2001");

		Thread.sleep(3000);

		WebElement SignInButton = driver
				.findElement(By.xpath("//*[@id=\"root\"]/div/div[1]/div/div[2]/div[2]/form/button"));
		SignInButton.click();

		Thread.sleep(5000);

		WebElement ClickOnContentCalendar = driver.findElement(By.linkText("Content Calendar"));
		ClickOnContentCalendar.click();

		Thread.sleep(2000);

		WebElement Searchbar = driver.findElement(By.xpath("//*[@id=\"user-search\"]"));
		Searchbar.sendKeys("Vaishnavi Gadge");

		Thread.sleep(2000);

		WebElement ClickOnName = driver.findElement(
				By.xpath("//*[@id=\"root\"]/div/div[1]/div[2]/div[2]/main/div/div/div/div[2]/div/div[2]/div/button"));
		ClickOnName.click();

		Thread.sleep(2000);

		WebElement AddPost = driver.findElement(By.xpath("//*[@id=\"2026-06-04\"]/div/div/div[2]/span/button"));
		AddPost.click();

	}

	@AfterMethod
	public void CloseTab() throws InterruptedException {
		Thread.sleep(3000);
		//driver.quit();
	}

}
