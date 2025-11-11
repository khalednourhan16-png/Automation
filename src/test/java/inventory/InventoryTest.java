package inventory;

import base.BaseTests;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;
import utils.DataDriven;

public class InventoryTest extends BaseTests {
    private LoginPage loginPage;
    private InventoryPage inventoryPage;

    @BeforeClass
    public void setLoginPage(){
        loginPage=new LoginPage(driver);
    }
    @Test
    public void loginWithValidData() {
        JSONObject user = DataDriven.getValidUser();
        loginPage.login(user.getString("username"), user.getString("password"));
        inventoryPage=new InventoryPage(driver);
    }

    @Test(dependsOnMethods ="loginWithValidData" )
    public void verifyInventoryPage(){
        Assert.assertTrue(inventoryPage.isTitleDisplayed(),"Title is not displayed");
        Assert.assertTrue(inventoryPage.isCartIconDisplayed(),"Cart icon is not displayed");
        Assert.assertEquals(inventoryPage.getProductsCount(),6,"Expected 6 products , but count mismatch");
    }



}
