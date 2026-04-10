package com.appium.tests;

import com.appium.base.BaseTest;
import com.appium.pages.LoginPage;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void verifyLogin() {
        LoginPage loginPage = new LoginPage();
        loginPage.login("vinoth", "welcome123");
    }
}