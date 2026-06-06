package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import utils.Base;

public class HomeTest extends Base {

    @Test
    public void verifyHomePage() throws Exception {
    	
        openBrowser();

        Assert.assertTrue(driver.getTitle().length() > 0);

        closeBrowser();
    }
}