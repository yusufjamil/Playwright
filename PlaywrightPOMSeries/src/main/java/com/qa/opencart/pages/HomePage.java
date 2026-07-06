package com.qa.opencart.pages;

import com.microsoft.playwright.Page;

public class HomePage 
{
	private Page page;
	
	private String search="input[name='search']";
	private String searchIcon="div#search button";
	private String searchPageHeader="div#content h1";
	private String loginLink="text=Login";
	private String myAccountLink="a[title='My Account']";
	
	public HomePage(Page page)
	{
		this.page=page;
	}
	
	public String getHomePageTitle()
	{
		String title=page.title();
		System.out.println(title);
		return title;
	}
	
	public String getHomePageUrl()
	{
		String url=page.url();
		System.out.println(url);
		return url;
	}
	
	public String doSearch(String productName)
	{
		page.fill(search, productName);
		page.click(searchIcon);
		String header=page.textContent(searchPageHeader);
		System.out.println(header);
		
		return header;
		
	}
	
	public LoginPage navigateToLoginPage()
	{
		page.click(myAccountLink);
		page.click(loginLink);
		
		return new LoginPage(page);
	}
}
