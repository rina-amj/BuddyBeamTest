package web.pages;

import org.openqa.selenium.WebDriver;

public class LoginPageWeb {

    WebDriver driver;

    public LoginPageWeb(WebDriver driver) {
        this.driver = driver;
    }

    public void performLogin() {
        System.out.println("Web Login Flow Initiated");
    }
}
