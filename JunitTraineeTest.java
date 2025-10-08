package com.JunitClass;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
public class JunitTraineeTest {
	
	@Test
	public void bar() {
System.out.println("bar");
	}
	@Test
	public void bar1() {
System.out.println("bar1");
	}
	@Test
	public void bar2() {
System.out.println("bar2");
	}
	@Before
	public void bar3() {
System.out.println("bar3");
	}
	@After
	public void bar4() {
System.out.println("bar4");
	}
	@BeforeClass
	public static void bar5() {
System.out.println("bar5");
	}
	@AfterClass
	public static void bar6() {
System.out.println("bar6");
}}
//
//o/p:
//	bar5        // @BeforeClass (once at start)
//	bar3        // @Before for first test
//	bar         // first test method
//	bar4        // @After for first test
//	bar3        // @Before for second test
//	bar1        // second test method
//	bar4        // @After for second test
//	bar3        // @Before for third test
//	bar2        // third test method
//	bar4        // @After for third test
//	bar6        // @AfterClass (once at end)




