package Tests;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class SampleTest {

    @BeforeSuite
    public void beforeSuiteMethod(){
        System.out.println("Executing Before Test Suite");
    }
    @Test
    public void testMethod(){
        System.out.println("Executing Test Method");
    }
    @AfterSuite
    public void afterSuiteMethod(){
        System.out.println("Executing Before Test Suite");
    }
}
