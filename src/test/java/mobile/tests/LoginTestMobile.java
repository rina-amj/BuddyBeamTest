package mobile.tests;

import base.BaseMobileTest;
import mobile.pages.LoginPageMobile;
import org.testng.annotations.Test;

public class LoginTestMobile extends BaseMobileTest {

    @Test
    public void verifyMobileLogin() {
        LoginPageMobile login = new LoginPageMobile(driver);
        login.performLogin();
    }
}
