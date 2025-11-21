package mobile.pages;

import io.appium.java_client.AppiumDriver;

public class LoginPageMobile {

    AppiumDriver driver;

    public LoginPageMobile(AppiumDriver driver) {
        this.driver = driver;
    }

    public void performLogin() {
        System.out.println("Mobile Login Flow Initiated");
    }
}
