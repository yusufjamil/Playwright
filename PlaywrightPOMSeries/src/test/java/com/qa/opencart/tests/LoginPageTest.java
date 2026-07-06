package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.AppConstants;

public class LoginPageTest extends BaseTest
{
    @BeforeTest
    public void loginPageSetup()
    {
        loginPage = homePage.navigateToLoginPage();
    }

    @Test(priority=1)
    public void loginPageNavigationTest()
    {
        String actualLoginPageTitle =
                loginPage.getLoginPageTitle();

        System.out.println("actual page title "
                + actualLoginPageTitle);

        Assert.assertEquals(
                actualLoginPageTitle,
                AppConstants.LOGIN_PAGE_TITLE);
    }

    @Test(priority=2)
    public void forgotPwdLinkExistTest()
    {
        Assert.assertTrue(
                loginPage.isForgotPwdLinkExist());
    }

    @Test(priority=3)
    public void appLoginTest()
    {
        Assert.assertTrue(
                loginPage.doLogin(
                        prop.getProperty("username").trim(),
                        prop.getProperty("password").trim()));
    }
}