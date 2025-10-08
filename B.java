package com.JunitClass;
import org.junit.Assert;
import org.junit.Ignore;
import org.junit.Test;

public class B {
	@Test
	public void test1() {
		Assert.assertTrue("check test1", false);
		System.out.println("test1");
	}
	@Ignore
	@Test
	public void test2() {
		System.out.println("test2");
	}
	@Test
	public void test3() {
		System.out.println("test3");
	}
	@Test
	public void test4() {
		Assert.assertTrue("check test4", true);
		System.out.println("test4");
}
	@Test
	public void test5() {
		Assert.assertTrue(true);
		System.out.println("test5");
}}
