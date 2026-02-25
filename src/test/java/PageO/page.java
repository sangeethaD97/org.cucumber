package PageO;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BaseClass.Baseclass;

public class page {
	public page(){
		PageFactory.initElements(Baseclass.driver,this);
		
	}
	
	 @FindBy(id="twotabsearchtextbox")
	    private WebElement search;
	 
	 public WebElement getSearch() {
	        return search;
	    }
	 
	 @FindBy(xpath="(//span[text()='Maybelline'])[2]")
	 private WebElement brand;
	 
	 public WebElement getbrand() {
		 return brand;
	 }
	 
	@FindBy(xpath="(//div[@class=\"a-section a-spacing-base desktop-grid-content-view\"])[1]")
	private WebElement firstproduct;
	
	public WebElement getfirstproduct() {
		return firstproduct;
	}
	@FindBy(xpath="//span[@id='productTitle']")
	private WebElement text;
	
	public WebElement gettext() {
		return text;
	}
	
	
	
	
	
	
	

}
