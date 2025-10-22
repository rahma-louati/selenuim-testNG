package com.todos.page;

import java.io.IOException;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import com.todos.utlis.BasePage;

public class TodoPage extends BasePage {

	public TodoPage() throws IOException {
		PageFactory.initElements(driver, this);
	}

	@FindBy(how = How.XPATH, using = "//input[@placeholder='What needs to be done?']")
	public static WebElement inputFiled;

	@FindBy(how = How.XPATH, using = "//label[normalize-space()='Adopter de bonnes pratiques de test']")
	public static WebElement textTodo;

	@FindBy(how = How.XPATH, using = "//input[@class='toggle']")
	public static WebElement checkbox;
	
	@FindBy(how = How.XPATH, using = "//button[@class='destroy']")
	public static WebElement removeBTN;

	public void submitTodo(String todo) {
		inputFiled.sendKeys(todo);
		inputFiled.sendKeys(Keys.ENTER);
	}

	public Boolean isElementDisplayed(WebElement element) {
		return element.isDisplayed();
	}

	public String checkElementContain(WebElement element) {
		return element.getText();
	}

	public Boolean isElementSelected(WebElement element) {
		return element.isSelected();
	}
	
	public Boolean remove(WebElement element) {
		return element.isSelected();
	}
	
	public void  click(WebElement element) {
		element.click();;
	}
	
	public String getPageSource() {
	    return driver.getPageSource();
	}

}
