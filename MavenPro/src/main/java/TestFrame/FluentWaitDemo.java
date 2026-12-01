package TestFrame;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;

public class FluentWaitDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofMinutes(2));
		d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
	 // Fluent Wait
	 // Wait is predefined interface from org.openqa.selenium package
	 // Fluent Wait is predefined class from org.openqa.selenium package
     // <WebDriver> Here we are specifying that scripts will be waited by Fluent wait
		
		Wait<WebDriver> Fluent = new FluentWait<WebDriver>(d)
				.withTimeout(Duration.ofMinutes(2))
				.pollingEvery(Duration.ofSeconds(4))
				.ignoring(Exception.class);
		
		WebElement username = Fluent.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']")));
		username.sendKeys("Admin");
		
		WebElement pass = Fluent.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='password']")));
		pass.sendKeys("admin123");
		
		WebElement loginBtn = Fluent.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type='submit']")));
		loginBtn.click();
		
		WebElement RecLink = Fluent.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(.,'Recruitment')]")));
		RecLink.click();
		
		WebElement AddBtn = Fluent.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(.,'Add')]")));
		AddBtn.click();
		
		WebElement Fname = Fluent.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='firstName']")));
		Fname.sendKeys("Kunal");
		
		WebElement MName = Fluent.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='middleName']")));
		MName.sendKeys("Girish");
		
		WebElement LName = Fluent.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='lastName']")));
		LName.sendKeys("Amberkar");
		
		WebElement Vacancy = Fluent.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@tabindex,'0')]")));
		Vacancy.click();
		
		WebElement VacancySelect = Fluent.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(.,'Senior QA Engineer')]")));
		VacancySelect.click();
		
		WebElement Email = Fluent.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[contains(@placeholder,'Type here')])[1]")));
		Email.sendKeys("demo@gmail.com");
		
		WebElement ContNo = Fluent.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[@placeholder='Type here'])[2]")));
		ContNo.sendKeys("8898745589");
		
		WebElement KeyWord = Fluent.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Enter comma seperated words...']")));
		KeyWord.sendKeys("Eng,Marathi,Hindi");
		
		WebElement DOB = Fluent.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='yyyy-dd-mm']")));
		DOB.click();
		
		WebElement DOBSelect = Fluent.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='oxd-calendar-date --selected --today']")));
		DOBSelect.click();
		
		WebElement Notes = Fluent.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[@placeholder='Type here']")));
		Notes.sendKeys("Hey");
		Thread.sleep(3000);
		
	 // Notes
	  // 1. visibilityOfElementLocated()
	    //  Checks whether an element is:
		 // - Present in the DOM.
		 //	- Visible on the webpage (displayed).
		 //	- Has a height and width greater than zero.
		 //	It does not check whether the element is enabled or ready to receive a click.
		
     //	2. elementToBeClickable()
	  // Checks whether an element is:
	  // - Present in the DOM.
	  // - Visible on the webpage.
	  // - Enabled.
		
	 //	Remember this simple rule:
		//	- visibilityOfElementLocated() → Wait until the element is visible.
		//	- elementToBeClickable() → Wait until the element is visible and enabled for clicking.
				
     // When an inner element is not clickable, inspect its parent or ancestor elements.
	 // The actual clickable element may be a parent container rather than the child element.
		WebElement Consent = Fluent.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[contains(@class,'oxd-checkbox-input-icon')]/parent::span")));
		Consent.click();			
	 // The reason was that you were trying to click the checkmark icon (<i>) instead of the actual checkbox container (<span>).
	 // Your original XPath located the inner icon, which was not the appropriate clickable target.
		
//		WebElement Consent = Fluent.until(ExpectedConditions.elementToBeClickable(By.xpath("//i[contains(@class,'oxd-checkbox-input-icon')]/parent::span")));
//		Consent.click();		Qc
	}
}
