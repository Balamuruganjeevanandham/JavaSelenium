package com.JunitClass;

import org.junit.Assert;

import org.junit.Ignore;
import org.junit.Test;


public class A {
	@Ignore
	@Test
	public void tester1() {
System.out.println("tester1");
	}
	@Test
	public void tester2() {
System.out.println("tester2");
	}
	@Test
	public void tester3() {
	Assert.assertTrue("tester3Case", false);;
System.out.println("tester3");
	}
	@Test
	public void tester4() {
	Assert.assertTrue("tester4Case", true);;
System.out.println("tester4");
}}
