package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class InventoryPage {
    private WebDriver driver;
    private By pageTitle = By.cssSelector(".title");
    private By cartIcon = By.cssSelector(".shopping_cart_link");
    private By productsList = By.cssSelector(".inventory_item");


    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isTitleDisplayed() {
        return driver.findElement(pageTitle).isDisplayed();
    }

    public boolean isCartIconDisplayed() {
        return driver.findElement(cartIcon).isDisplayed();
    }

    public int getProductsCount() {
        List<WebElement> products=driver.findElements(productsList);
        return products.size();
    }

}











//        public void verifyInventoryPage(){
//            WebElement title= driver.findElement(pageTitle);
//            WebElement cart= driver.findElement(cartIcon);
//            List<WebElement>products=driver.findElements(productsList);
//
//            if (title.isDisplayed()){
//                System.out.println("Title is displayed");
//            }
//            else
//            {
//                System.out.println("Title isnot displayed");
//            }
//
//            if (cart.isDisplayed()){
//                System.out.println("Cart icon is displayed" + cart.getText());
//            }
//            else {
//                System.out.println("Cart icon isnot displayed");
//            }
//
//            if (products.size()==6){
//                System.out.println("products are displayed"+" "+ products.size());
//            }
//            else {
//                System.out.println("Expected 6 products, but not found" +products.size());
//            }






