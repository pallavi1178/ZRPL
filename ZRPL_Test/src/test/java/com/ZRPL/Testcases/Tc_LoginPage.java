package com.ZRPL.Testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.ZRPL.Pageobjects.LoginPage;
import com.ZRPL.Utilities.BaseClass;

public class Tc_LoginPage extends BaseClass {

	LoginPage login;
	WebDriverWait wait;

	@BeforeMethod
	public void initObjects() {
		login = new LoginPage(driver);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	private void openLogin() {
		wait.until(ExpectedConditions.visibilityOf(login.getLogin()));
		login.getLogin().click();
		wait.until(ExpectedConditions.visibilityOf(login.getLoginWithGoogleButton()));
	}

	@Test(priority = 1, description = "Instituational Email Login")
	public void testInstitutionalEmailLogin() {
		SoftAssert softAssert = new SoftAssert();
		try {
			System.out.println("Test Institutional Email Login");
			openLogin();
			login.getCredentialsInputField().sendKeys(institutionalEmail);
			System.out.println("Trying to login with the institutional email: "+institutionalEmail);
			login.getContinueButton().click();
			wait.until(ExpectedConditions.visibilityOf(login.getCancelButton()));
			String message = login.getSignInSuccessUserMessage().getText();
			System.out.println(message);
			softAssert.assertTrue(message.toLowerCase().contains("login"),"Sign In Success User Message Not Found: " + message);
		} catch (Exception e) {
			System.out.println("Test using Institutional Email Login Failed...... " + e.getMessage());
			softAssert.fail("Test using Institutional Email Login Failed");
		} finally {
			softAssert.assertAll();
		}
	}

	@Test(priority = 2, description = "Personal Email Login")
	public void testPersonalEmailLogin() {
		SoftAssert softAssert = new SoftAssert();
		try {
			System.out.println("Test Personal Email Login");
			openLogin();
			login.getCredentialsInputField().sendKeys(personalEmail);
			System.out.println("Trying to login with the Personal email: "+personalEmail);
			login.getContinueButton().click();
			wait.until(ExpectedConditions.visibilityOf(login.getEnterOTPText()));
			String otpText = login.getEnterOTPText().getText();
			softAssert.assertTrue(otpText.toLowerCase().contains("otp"),"Enter OTP Assertion Failed. Actual: " + otpText);
		} catch (Exception e) {
			System.out.println("Test using Personal Email Login Failed...... " + e.getMessage());
			softAssert.fail("Test using Personal Email Login Failed");
		} finally {
			softAssert.assertAll();
		}
	}

	@Test(priority = 3, description = "Mobile Number Login")
	public void testMobileLogin() {
		SoftAssert softAssert = new SoftAssert();
		try {
			System.out.println("Test Mobile Number Login");
			openLogin();
			login.getCredentialsInputField().sendKeys(mobileNumber);
			System.out.println("Trying to login with the Mobile Number: "+mobileNumber);
			login.getContinueButton().click();
			wait.until(ExpectedConditions.visibilityOf(login.getEnterOTPText()));
			softAssert.assertTrue(login.getEnterOTPText().isDisplayed(),"OTP screen not displayed for Mobile Login");
		} catch (Exception e) {
			System.out.println("Test using Mobile Login Failed......" + e.getMessage());
			softAssert.fail("Test using Mobile Login Failed");
		} finally {
			softAssert.assertAll();
		}
	}

	@Test(priority = 4, description = "Google Account Login")
	public void testGoogleLogin() {
		SoftAssert softAssert = new SoftAssert();
		try {
			System.out.println("Test Google Login");
			openLogin();
			login.getLoginWithGoogleButton().click();
			wait.until(ExpectedConditions.urlContains("accounts.google.com"));
			String currentUrl = driver.getCurrentUrl();
			softAssert.assertTrue(currentUrl.contains("accounts.google.com"),"Google Login Redirection Failed. URL: " + currentUrl);
		} catch (Exception e) {
			System.out.println("Test using Google Login Failed..... " + e.getMessage());
			softAssert.fail("Test using Google Login Failed");
		} finally {
			softAssert.assertAll();
		}
	}

	@Test(priority = 5, description = "Invalid OTP Verification")
	public void testInvalidOTP() {
		SoftAssert softAssert = new SoftAssert();
		try {
			System.out.println("Test Invalid OTP Verification");
			openLogin();
			login.getCredentialsInputField().sendKeys(mobileNumber);
			login.getContinueButton().click();
			wait.until(ExpectedConditions.visibilityOf(login.getEnterOTPText()));
			login.getOtpDigit1().sendKeys("1"); 
			login.getOtpDigit2().sendKeys("2");
			login.getOtpDigit3().sendKeys("3");
			login.getOtpDigit4().sendKeys("4");
			login.getOtpDigit5().sendKeys("5");
			login.getOtpDigit6().sendKeys("6");
			login.getVerifyOTPButton().click();
			String errorMsg = login.getErrorMessage().getText();
			softAssert.assertTrue(errorMsg.toLowerCase().contains("incorrect"),"Incorrect OTP validation failed");
		} catch (Exception e) {
			System.out.println("Test using Ivalid OTP Verification Failed..... " + e.getMessage());
			softAssert.fail("Test using Ivalid OTP Verification Failed: "+e.getMessage());
		} finally {
			softAssert.assertAll();
		}
	}
	
	@Test(priority = 6, description = "Resend OTP Blocked When Timer is Visible")
	public void testResendOTPBlockedUsingTimerText() {
	    SoftAssert softAssert = new SoftAssert();
	    try {
	    	System.out.println("Test Resend OTP Behaviour");
	        openLogin();
	        login.getCredentialsInputField().sendKeys(mobileNumber);
	        login.getContinueButton().click();
	        WebElement timerElement = wait.until( ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(text(),'Resend OTP in')]")));
	        String timerText = timerElement.getText();
	        System.out.println("Timer Text: " + timerText);
	        softAssert.assertTrue(timerText.toLowerCase().contains("resend"),"Resend OTP restriction not applied (timer not visible)");
	    } catch (Exception e) {
	    	System.out.println("Resend OTP Timer Test Failed..... "+e.getMessage());
	        softAssert.fail("Resend OTP Timer Test Failed: " + e.getMessage());
	    } finally {
	        softAssert.assertAll();
	    }
	}
	
	@DataProvider(name = "invalidEmailData")
	public Object[][] getInvalidEmailData() {
	    return new Object[][] {
	        {"abc@", "invalid"},
	        {"abcgmail.com", "invalid"},
	        {"abc@@gmail.com", "invalid"},
	        {"@gmail.com", "invalid"},
	        {"abc@.com", "invalid"},
	        {"abc@com", "invalid"},
	        {"   abc@gmail.com   ", "invalid"},
	        {"abc#gmail.com", "invalid"}
	    };
	}
	
	@Test(priority = 7, dataProvider = "invalidEmailData", description = "Email Validation Edge Cases")
	public void testInvalidEmailFormats(String email, String expectedError) {
	    SoftAssert softAssert = new SoftAssert();
	    try {
	        System.out.println("Testing email: " + email);
	        openLogin();
	        login.getCredentialsInputField().clear();
	        login.getCredentialsInputField().sendKeys(email);
	        login.getContinueButton().click();
	        wait.until(ExpectedConditions.visibilityOf(login.getErrorMessage()));
	        String actualError = login.getErrorMessage().getText();
	        System.out.println("Error Message: " + actualError);
	        softAssert.assertTrue(actualError.toLowerCase().contains(expectedError),"Validation failed for email: " + email + " Actual: " + actualError);
	    } catch (Exception e) {
	    	System.out.println("Test failed for email: " + email+ " "+ e.getMessage());
	        softAssert.fail("Test failed for email: " + email+ " "+ e.getMessage());
	    } finally {
	        softAssert.assertAll();
	    }
	}
	
	@DataProvider(name = "mobileNumberData")
	public Object[][] getMobileNumberData() {
	    return new Object[][] {
	        {"12345", "exactly"},
	        {"123456789012", "exactly"},
	        {"5123456789", "valid 10-digit"},
	        {"0123456789", "valid 10-digit"},
	        {"+919876543210", "invalid"},
	        {"98765 43210", "invalid"},
	        {"98abc54321", "invalid"},
	        {"98765@3210", "invalid"},
	        {"1234567890", "digit mobile number"},

	    };
	}
	
	@Test(priority = 8, dataProvider = "mobileNumberData", description = "Mobile Number Edge Case Validation")
	public void testMobileNumberValidation(String mobile, String expectedResult) {
	    SoftAssert softAssert = new SoftAssert();
	    try {
	        System.out.println("Testing Mobile Number: " + mobile);
	        openLogin();
	        login.getCredentialsInputField().clear();
	        login.getCredentialsInputField().sendKeys(mobile);
	        login.getContinueButton().click();
	            wait.until(ExpectedConditions.visibilityOf(login.getErrorMessage()));
	            String actualError = login.getErrorMessage().getText();
	            System.out.println("Actual Error: " + actualError);
	            softAssert.assertTrue(actualError.toLowerCase().contains(expectedResult.toLowerCase()),"Validation failed for mobile: " + mobile +" Expected: " + expectedResult +" Actual: " + actualError);
	    } catch (Exception e) {
	    	System.out.println("Test failed for mobile: " + mobile + " | Error: " + e.getMessage());
	        softAssert.fail("Test failed for mobile: " + mobile + " | Error: " + e.getMessage());
	    } finally {
	        softAssert.assertAll();
	    }
	}
}