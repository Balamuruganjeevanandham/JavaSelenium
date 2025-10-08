package com.JunitClass;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.poi.common.usermodel.Fill;
import org.apache.poi.ss.usermodel.DateUtil;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import org.pojo.Pojo;
import org.testing.BaseClass;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;

public class C extends BaseClass {
@BeforeClass
public static void launchURL() {
	BrowserLaunch();
	launchURL("https://www.facebook.com/"); 
}
@Before
public void date() {
	Date da = new Date();
System.out.println(da);
}
@Test
public void Testcase() {
Pojo p = new Pojo();

FillText(p.getUser(), "Bala");
FillText(p.getPass(), "cgch");
btnClick(p.getLogin());

}
@After
public void dates() {
Date day = new Date();
System.out.println(day);
}
@AfterClass
public static void browserQuit() {
browserQuit();
}
}

