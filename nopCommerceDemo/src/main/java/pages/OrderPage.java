package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class OrderPage {
	private WebDriver driver;
	By Books_link = By.linkText("Books");
	By add_cart = By.xpath("//*[@id=\"main\"]/div/div[3]/div/div[2]/div[2]/div[2]/div/div/div[1]/div/div[2]/div[3]/div[2]/button[1]");
    By shopping_cart = By.cssSelector("span.cart-label");
    By terms = By.id("termsofservice");
    By checkout_button= By.id("checkout");
    By search_box = By.id("small-searchterms");
    By search_button = By.xpath("//*[@id=\"small-search-box-form\"]/button");
    By add_cart_search = By.xpath("//*[@id=\"main\"]/div/div[2]/div/div[2]/div[3]/div/div[2]/div/div/div/div/div[2]/div[3]/div[2]/button[1]");
    By drop_down_locator = By.id("customerCurrency");
    By link_locator = By.tagName("a");
	
	public OrderPage(WebDriver driver) {
		this.driver =driver;	
	}
	
	public void OrderItem() {
		driver.findElement(Books_link).click();
		driver.findElement(add_cart).click();
		driver.findElement(shopping_cart).click();
		driver.findElement(terms).click();
		driver.findElement(checkout_button).click();
	}	
	public void SearchByitem(String item) {
		driver.findElement(search_box).sendKeys(item);
		driver.findElement(search_button).click();
		driver.findElement(add_cart_search).click();	
	}
	
	public void select_dropdown() {
		WebElement drop_down = driver.findElement(drop_down_locator);
		Select  s = new Select(drop_down);
		s.selectByVisibleText("Euro");
		System.out.println("Title of this application is :"+ driver.getTitle());
	}
	
	public void printLinkTexts() {
		List<WebElement> all_links = driver.findElements(link_locator);
		System.out.println("link count is :"+ all_links.size());
		for(WebElement link: all_links) {
			System.out.println(link.getText());
		}
		
	}

}
