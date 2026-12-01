package TestFrame;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Implicit_Wait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofMinutes(2));
		d.get("https://homeloans.hdfc.bank.in/");
		
		String parent = d.getWindowHandle();
		
		Actions a = new Actions(d);
		WebDriverWait w = new WebDriverWait(d, Duration.ofMinutes(3));
		
		WebElement login = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@title='Login']")));
		a.moveToElement(login).perform();
		
		WebElement CustLogin = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//a[@title='Customer Login'])[1]")));
		CustLogin.click();
		
		for(String newTab:d.getWindowHandles()) {
			d.switchTo().window(newTab);
		}
		
		WebElement SignupLink = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//a[contains(.,'Sign Up')])[2]")));
		SignupLink.click();
		
		WebElement Name = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='full_name']")));
		Name.sendKeys("Kunal");
		
		WebElement DOB = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[contains(@name,'dob')]")));
		DOB.sendKeys("15-02-2002");
		
		WebElement Email = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='email']")));
		Email.sendKeys("DemoTest@gmail.com");
		
		WebElement PhoneNo = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='mobile_no']")));
		PhoneNo.sendKeys("8878945587");
		
		WebElement NextBtn = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(.,'Next')]")));
		NextBtn.click();
		
		WebElement StartApp = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(.,'Start My Application')]")));
		StartApp.click();
		
		WebElement ResInd = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[@type='button'])[2]")));
		ResInd.click();
		
		WebElement EKyc = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(@class,'MarginGutter')]")));
		EKyc.click();
		
		WebElement Agree = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[@class='checkbox'])[4]")));
		Agree.click();
		
		WebElement HereBy = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[@type='checkbox'])[5]")));
		HereBy.click();
		
		WebElement ProceedBtn = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(.,'Proceed to eKYC')]")));
		ProceedBtn.click();
		
		WebElement AdharNo = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='password']")));
		AdharNo.sendKeys("4654654654684");
		
		WebElement GetOtpBtn = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(.,'Get OTP')]")));
		GetOtpBtn.click();
		
		
		
		

	}

}
