package com.ZRPL.Pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//button[contains(@class,'accountTrigger')]")
	WebElement login;

	public WebElement getLogin()
	{
		return login;
	}

	@FindBy(xpath = "//input[contains(@class,'signIn-input-TRK')]")
	WebElement credentialsInputField;

	public WebElement getCredentialsInputField()
	{
		return credentialsInputField;
	}

	@FindBy(xpath = "//button[contains(@class,'signIn-google_button-FDP')]")
	WebElement loginWithGoogleButton;

	public WebElement getLoginWithGoogleButton()
	{
		return loginWithGoogleButton;
	}

	@FindBy(xpath = "//button[contains(text(),'Continue')]")
	WebElement continueButton;

	public WebElement getContinueButton()
	{
		return continueButton;
	}

	@FindBy(xpath = "//button[contains(@class,'transition')]")
	WebElement cancelButton;

	public WebElement getCancelButton()
	{
		return cancelButton;
	}

	@FindBy(xpath = "//p[contains(@class,'signIn-success_user_message')]")
	WebElement signInSuccessUserMessage;

	public WebElement getSignInSuccessUserMessage()
	{
		return signInSuccessUserMessage;
	}

	@FindBy(xpath = "//p[contains(@class,'signIn-subheading')]")
	WebElement enterOTPText;

	public WebElement getEnterOTPText()
	{
		return enterOTPText;
	}

	@FindBy(xpath = "//p[contains(@class,'signIn-error')]")
	WebElement errorMessage;

	public WebElement getErrorMessage()
	{
		return errorMessage;
	}

	@FindBy(xpath = "//input[contains(@aria-label,'Digit 1')]")
	WebElement otpDigit1;

	public WebElement getOtpDigit1()
	{
		return otpDigit1;
	}

	@FindBy(xpath = "//input[contains(@aria-label,'Digit 2')]")
	WebElement otpDigit2;

	public WebElement getOtpDigit2()
	{
		return otpDigit2;
	}

	@FindBy(xpath = "//input[contains(@aria-label,'Digit 3')]")
	WebElement otpDigit3;

	public WebElement getOtpDigit3()
	{
		return otpDigit3;
	}

	@FindBy(xpath = "//input[contains(@aria-label,'Digit 4')]")
	WebElement otpDigit4;

	public WebElement getOtpDigit4()
	{
		return otpDigit4;
	}

	@FindBy(xpath = "//input[contains(@aria-label,'Digit 5')]")
	WebElement otpDigit5;

	public WebElement getOtpDigit5()
	{
		return otpDigit5;
	}

	@FindBy(xpath = "//input[contains(@aria-label,'Digit 6')]")
	WebElement otpDigit6;

	public WebElement getOtpDigit6()
	{
		return otpDigit6;
	}

	@FindBy(xpath = "//button[contains(@class,'signIn-verifyOTP')]")
	WebElement verifyOtpButton;

	public WebElement getVerifyOTPButton()
	{
		return verifyOtpButton;
	}
	
	@FindBy(xpath = "//p[contains(@class,'resendOtp')]")
	WebElement resendOTPButton;
	
	public WebElement getResendOTPButton()
	{
		return resendOTPButton;
	}
	
	@FindBy(xpath = "//div[contains(text(),'OTP sent successfully!')]")
	WebElement OTPMessage;
	
	public WebElement getOTPMessage()
	{
		return OTPMessage;
	}
}
