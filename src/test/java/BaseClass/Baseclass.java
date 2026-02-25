package BaseClass;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Baseclass {
	
	public static WebDriver driver;
	
	public void browserlaunch() {
		WebDriverManager.chromedriver().setup();
		ChromeOptions option=new ChromeOptions();
		option.addArguments("--remote-allow-origins=*");
		driver=new ChromeDriver(option);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	public void URL(String url) {
		driver.navigate().to(url);
	}
	public void SearchClick(WebElement element,String name) {
		element.sendKeys(name);
		element.submit();
		
	}
	public void gettext(WebElement element) {
		element.getText();
		System.out.println(element.getText());
		
	}
	public void ButtonClick(WebElement element) {
		element.click();
	}
	
	public void scrolldown() {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)");
	}
	

}
