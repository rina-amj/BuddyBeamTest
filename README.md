# Buddy Beam Automation Framework

This repository contains the automation framework for the Buddy Beam Mobile and Web applications.

## Objective
To provide a scalable, maintainable automation structure mapped feature-wise to existing Figma designs before application development begins.

## Tech Stack
- Java 17
- Appium (UIAutomator2)
- Selenium WebDriver
- TestNG
- Maven

## Framework Structure

base/
- BaseMobileTest.java : Handles mobile session lifecycle
- BaseWebTest.java : Handles web browser lifecycle

drivers/
- DriverFactory.java : Centralized driver management for Mobile & Web

mobile.pages/
- Page Objects for Mobile features (Login, Signup, Dashboard, Learner Profile, etc.)

mobile.tests/
- Feature-wise Mobile Test classes

web.pages/
- Page Objects for Web features

web.tests/
- Feature-wise Web Test classes

utils/
- Reserved for shared utility classes (waits, config, screenshots, helpers)

## Current Status
✅ Feature-wise framework structure created based on Figma designs  
✅ Ready for APK / Web build integration  
✅ Scalable and modular architecture  

## Future Scope
- Locator integration
- Role-based flow handling
- Reporting integration
- CI/CD pipeline setup
