package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.RcbHomePage;
import utils.Base;

public class NewsTest extends Base {

    @Test
    public void verifyNewsPage() throws Exception {

        openBrowser();

        RcbHomePage hp = new RcbHomePage(driver);

        hp.clickNews();

        Assert.assertFalse(driver.getCurrentUrl().isEmpty());

        closeBrowser();
    }
}