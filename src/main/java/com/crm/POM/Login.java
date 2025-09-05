package com.crm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class Login 
{
 @FindBy(xpath = "//input[@name ='username']")
 //public WebElement user;
 private WebElement user;
 
 @FindBy(name = "password")
 //public WebElement password;
 private WebElement password;
 
 @FindBy(css = "button[type='submit']")
 //public WebElement login_button;
 private WebElement login_button;
 
 public Login(WebDriver driver)
 {
	 PageFactory.initElements(driver, this);
 } 
 
 public void username(String data)
 {
	user.sendKeys(data); 
 }

 public void password(String data)
 {
	 password.sendKeys(data); 
 }

 public void login_button()
 {
	 login_button.click(); 
 }
 
}
