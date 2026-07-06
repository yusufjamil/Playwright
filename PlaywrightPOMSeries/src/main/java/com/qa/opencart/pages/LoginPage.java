package com.qa.opencart.pages;

import com.microsoft.playwright.Page;

public class LoginPage 
{
	private Page page;
	private String emailAddress="#input-email";
	private String password="#input-password";
	private String myAccountLink="a[title='My Account']";
	private String loginButton="[value='Login']";
	private String logoutButton="text=Logout";
	private String forgotPasswordLink="//a[text()='Forgotten Password'][1]";
	
	public LoginPage(Page page)
	{
		this.page=page;
	}
	
	public String getLoginPageTitle()
	{
		return page.title();
	}
	
	public boolean isForgotPwdLinkExist()
	{
		return page.isVisible(forgotPasswordLink);
	}
	
	public boolean doLogin(String appUsername,String appPassword)
	{
		System.out.println("App credentials " + appUsername + " " + appPassword);
		page.fill(emailAddress, appUsername);
		page.fill(password, appPassword);
		page.click(loginButton);
		page.click(myAccountLink);
		if(page.isVisible(logoutButton))
		{
			System.out.println("User is successfully logged in");
			return true;
		}
		return false;
	}
	
	
}
