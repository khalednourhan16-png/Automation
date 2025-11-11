package login;

import base.BaseTests;
import org.json.JSONObject;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.DataDriven;

public class LoginTest extends BaseTests {
    private LoginPage loginPage;

    String username="standard_user";
    String password="secret_sauce";
    String invalidUsername="wrong_user";
    String invalidPassword="wrong_pass";

    @BeforeClass
    public void setLoginPage(){
        loginPage=new LoginPage(driver);
    }


    @Test
    public void loginWithValidData() {
        JSONObject user = DataDriven.getValidUser();
        loginPage.login(user.getString("username"), user.getString("password"));
    }

    @Test
    public void loginWithInvalidData() {
        JSONObject user = DataDriven.getInvalidUser();
        loginPage.login(user.getString("username"), user.getString("password"));
        String actualError=loginPage.printErrormessage();
        Assert.assertTrue(actualError.contains("Username and password don't match"),"Expected error message to contain 'Username and password don't match' but found: "+actualError);
    }

    @Test
    public void loginWithEmptypassword(){
        JSONObject user = DataDriven.getEmptyPassword();
        loginPage.login(user.getString("username"), user.getString("password"));
        String actualError= loginPage.printErrormessage();
        Assert.assertTrue(actualError.contains("Password is required"),"Expected error message to contain 'Password is required' but found: "+actualError);
    }

}






//    @DataProvider(name = "loginData")
//    public Object[][]loginData(){
//        return new Object[][]{
//                {"standard_user","secret_sauce"},
//                {"wrong_user","wrong_pass"},
//                {"standard_user",""}
//        };
//    }
//
//    @Test(dataProvider = "loginData")
//    public void loginTest(String username,String password){
//        driver.get("https://www.saucedemo.com/");
//        loginPage.login(username, password);
//        loginPage.printErrormessage();
//    }





