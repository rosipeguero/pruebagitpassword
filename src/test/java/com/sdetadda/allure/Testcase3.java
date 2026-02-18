package com.sdetadda.allure;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

public class Testcase3 {
  @Test
  public void testMethod3() {
	  throw new SkipException("testMethod3 will be skepped");
  }
  
  @Test
  public void testMethod4() {
	  throw new SkipException("testMethod4 will be skepped");
  }
}
