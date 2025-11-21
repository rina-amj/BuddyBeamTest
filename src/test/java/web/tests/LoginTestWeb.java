package web.tests;

import base.BaseWebTest;
import org.testng.annotations.Test;
import web.pages.LoginPageWeb;

public class LoginTestWeb extends BaseWebTest {

    @Test
    public void verifyWebLogin() {
        LoginPageWeb login = new LoginPageWeb(driver);
        login.performLogin();
    }
}
