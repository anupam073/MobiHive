# Mobile Application Automation Framework

## 1. Project Overview

This project is a mobile automation testing framework developed using **Java, Appium, Selenium, TestNG, and Maven**.

It automates end-to-end test scenarios for the Sauce Labs My Demo App Android application.

### Key Features

- Android mobile application automation using Appium.
- Java-based automation framework.
- Page Object Model (POM) design pattern.
- Test execution using TestNG.
- Explicit waits for synchronization.
- Maven-based dependency management.
- Automatic screenshot capture on test failure.
- Configurable device and application properties.
- TestNG and Maven Surefire execution reports.

## 2. Technology Stack

| Technology | Version |
|---|---|
| Java JDK | 17 |
| Appium | 2.19 |
| Appium UiAutomator2 Driver | Compatible with Appium 2 |
| Selenium | 4.13.0 |
| TestNG | 7.11.0 |
| Maven | 3.9|
| Node.js | 20 |
| Android SDK | Compatible installed version |


**Note:** Python is not required to execute this Java automation framework. Node.js and npm are required to install and run Appium.

## 3. Environment Prerequisites

Install the following software before executing the automation suite.

### Java JDK

Download and install JDK 17:

https://www.oracle.com/java/technologies/downloads/

Verify installation:

```bash
java -version
javac -version
```

### Node.js and npm

Appium requires Node.js and npm.

Download:

https://nodejs.org/

Verify:

```bash
node -v
npm -v
```

### Maven

Download:

https://maven.apache.org/download.cgi

Verify:

```bash
mvn -version
```

### Appium Server

Install Appium globally:

```bash
npm install -g appium
```

Verify:

```bash
appium -v
```

Install the UiAutomator2 driver:

```bash
appium driver install uiautomator2
```

Verify installed drivers:

```bash
appium driver list --installed
```

### Android Studio and SDK

Download Android Studio:

https://developer.android.com/studio

Install/configure:

- Android SDK
- Android SDK Platform Tools
- Android SDK Build Tools
- Android Emulator
- Android SDK Command-line Tools

Set the Android SDK environment variable.

Windows example:

```text
ANDROID_HOME=C:\Users\<USERNAME>\AppData\Local\Android\Sdk
```

Add these paths to the system `Path`:

```text
%ANDROID_HOME%\platform-tools
%ANDROID_HOME%\emulator
%ANDROID_HOME%\cmdline-tools\latest\bin
```

Verify ADB:

```bash
adb version
```

### Python (Optional)

Python is not needed for this Java framework. If Python-based utilities are added later, install Python 3.10 or newer:

https://www.python.org/downloads/

Verify:

```bash
python --version
```

## 4. Emulator / Physical Device Setup

### Option A: Android Emulator

1. Open Android Studio.
2. Navigate to **Device Manager**.
3. Create a new Android Virtual Device.
4. Select and download a compatible Android system image.
5. Start the emulator.

Verify the connected device:

```bash
adb devices
```

### Option B: Physical Android Device

1. Enable Developer Options.
2. Enable USB Debugging.
3. Connect the device through USB.
4. Accept the USB debugging authorization prompt.
5. Verify the connected device:

```bash
adb devices
```

Example:

```text
List of devices attached
a3595e66    device
```

Update `deviceName` in `config.properties` to match your connected device or emulator.

## 5. Application Setup

Application: **Sauce Labs My Demo App (Android)**

Official application repository:

https://github.com/saucelabs/my-demo-app-android

Download the APK from the repository's Releases section and install it:

```bash
adb install <path-to-apk>
```

Application details:

```properties
packageName=com.saucelabs.mydemoapp.android
activityName=com.saucelabs.mydemoapp.android.view.activities.SplashActivity
```

Verify the launch activity:

```bash
adb shell cmd package resolve-activity --brief com.saucelabs.mydemoapp.android
```

## 6. Project Structure

The following is an example structure. Keep the actual package names and paths used in your repository.

```text
MobileAutomationFramework
├── src
│   ├── main
│   │   └── java
│   │       └── com.Mobile
│   │           ├── Base
│   │           │   └── Base.java
│   │           ├── Pages
│   │           │   ├── LoginPage.java
│   │           │   ├── ProductsPage.java
│   │           │   ├── CartPage.java
│   │           │   └── CheckoutPage.java
│   │           └── Utils
│   │               ├── ConfigReader.java
│   │               ├── WaitUtils.java
│   │               └── ScreenshotUtils.java
│   └── test
│       ├── java
│       │   └── com.Mobile.Tests
│       │       ├── LoginCheckoutTest.java
│       │       ├── NegativeLoginTest.java
│       │       └── ProductScrollTest.java
│       └── resources
│           ├── config.properties
│           └── testng.xml
├── screenshots
├── test-output
├── pom.xml
└── README.md
```

## 7. Configuration

Update `src/test/resources/config.properties`.

Example:

```properties
deviceName=a3595e66
platformName=Android
automationName=UiAutomator2

packageName=com.saucelabs.mydemoapp.android
activityName=com.saucelabs.mydemoapp.android.view.activities.SplashActivity

implicitWait=0
```

Update `deviceName` according to the connected Android device or emulator.

The framework uses explicit waits for element synchronization. Keep the implicit wait at zero to avoid mixing implicit and explicit waits.

## 8. Clone the Repository

Clone the project:

```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
```

Navigate to the project directory:

```bash
cd MobileAutomationFramework
```

Download Maven dependencies and compile the project:

```bash
mvn clean install -DskipTests
```

## 9. Test Execution

Before execution, ensure that:

- The Android emulator or physical device is running and visible in `adb devices`.
- The application is installed on the device.
- Appium and UiAutomator2 are installed.
- Port `4723` is available.

### Execute the complete test suite

```bash
mvn clean test
```

### Execute a specific test class

```bash
mvn clean test -Dtest=LoginCheckoutTest
```

### Execute using TestNG XML

```bash
mvn clean test -Dsurefire.suiteXmlFiles=src/test/resources/testng.xml
```

### Appium Server

The framework starts and stops the Appium server programmatically through `AppiumServiceBuilder`.

Ensure port `4723` is available before execution. Do not start a second Appium server on the same port.

If you prefer manual server startup, remove/disable programmatic server startup in the framework and run:

```bash
appium --address 127.0.0.1 --port 4723
```

## 10. Test Scenarios

| Test Case | Description |
|---|---|
| TC_01 | Verify successful application checkout flow |
| TC_02 | Verify login with invalid credentials |
| TC_03 | Verify product listing and scrolling |
| TC_04 | Verify product addition to cart |

### Successful Checkout Flow

1. Launch the application.
2. Verify the Products page.
3. Select a product.
4. Add the product to the cart.
5. Open the My Cart page.
6. Verify the selected product.
7. Proceed to checkout.
8. Enter login credentials when prompted.
9. Enter customer details.
10. Verify the order summary and total.
11. Complete the order.
12. Verify the order success message.

## 11. Test Execution Reports

TestNG generates execution reports after the test suite completes.

### TestNG HTML Report

```text
test-output/index.html
```

### Maven Surefire Reports

```text
target/surefire-reports/
```

The Surefire directory contains generated XML and text execution results. The exact HTML report location depends on the reporting configuration.

### Sample Test Execution Summary

The following is an **illustrative example only**, not an actual execution result.

| Test Case | Status |
|---|---|
| TC_01 - Successful Checkout | PASS |
| TC_02 - Negative Login | PASS |
| TC_03 - Product Scroll | PASS |
| TC_04 - Add to Cart | PASS |

Example summary:

```text
Total Tests : 4
Passed      : 4
Failed      : 0
Skipped     : 0
Pass Rate   : 100%
```

### Add a Report Screenshot

After running the suite, capture the generated TestNG HTML report and save the screenshot at:

```text
docs/images/test-execution-report.png
```

Display it in this README by adding:

```markdown
![Test Execution Report](docs/images/test-execution-report.png)
```

Only add the screenshot after an actual test execution. Replace the illustrative sample results above with your real test results before presenting the repository as complete.

## 12. Failure Screenshot Handling

When a test fails, the framework captures a screenshot automatically.

Screenshots are saved in:

```text
screenshots/
```

Example:

```text
screenshots/
├── verifySuccessfulCheckout.png
└── verifyNegativeLogin.png
```

This helps identify UI failures and supports debugging.

## 13. Troubleshooting

| Issue | Possible Solution |
|---|---|
| Device not detected | Check USB debugging and run `adb devices` |
| Appium server startup failure | Verify port 4723 is available |
| UiAutomator2 driver missing | Run `appium driver install uiautomator2` |
| Application not launching | Verify package name and activity name |
| Element not found | Inspect the current page source and validate locators |
| Maven dependency issue | Run `mvn clean install -U` |
| Screenshot not generated | Verify screenshot directory permissions |

## 14. Future Enhancements

- iOS automation support using XCUITest.
- Parallel execution across multiple devices.
- Jenkins CI/CD integration.
- Allure or ExtentReports integration.
- API automation using RestAssured.
- Cross-platform test execution.
- Cloud device execution using BrowserStack.

## 15. Author

**Anupam Mohanty**

QA Automation Engineer | SDET

Technologies: Java | Selenium | Appium | TestNG | Maven | Jenkins

LinkedIn: https://www.linkedin.com/in/anupammohanty1/

---

**Project:** Mobile Application Automation Framework

**Purpose:** Automated functional testing of Android mobile applications.
