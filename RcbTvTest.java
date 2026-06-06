package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.RcbHomePage;
import utils.Base;

public class RcbTvTest extends Base {

    @Test
    public void verifyRcbTvPage() throws Exception {

        openBrowser();

        RcbHomePage hp = new RcbHomePage(driver);

        hp.clickRcbTv();

        Assert.assertFalse(driver.getCurrentUrl().isEmpty());

        closeBrowser();
    }
}
