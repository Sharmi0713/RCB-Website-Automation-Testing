package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.RcbHomePage;
import utils.Base;

public class BarCafeTest extends Base {

    @Test
    public void verifyBarCafePage() throws Exception{

        openBrowser();

        RcbHomePage hp = new RcbHomePage(driver);

        hp.clickBarCafe();

        Assert.assertFalse(driver.getCurrentUrl().isEmpty());

        closeBrowser();
    }
}