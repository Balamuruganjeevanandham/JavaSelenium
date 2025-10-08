package com.JunitClass;

import org.junit.Test;
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

//@RunWith(Suite.class)
//@SuiteClasses({A.class,B.class})
public class Runall {

	@Test
	public void tc() {
		Result r = JUnitCore.runClasses(A.class,B.class);
		System.out.println("Get Run Count :"+r.getRunCount());
		System.out.println("Get Ignore Count :"+r.getIgnoreCount());
		System.out.println("Get Failure Count :"+r.getFailureCount());
		System.out.println("Result :"+r.wasSuccessful());
		System.out.println("Pass Count :"+(r.getRunCount()-r.getFailureCount()));
	}	
}
