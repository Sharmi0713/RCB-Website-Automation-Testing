package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.RcbHomePage;
import utils.Base;

public class FixturesTest extends Base {

    @Test
    public void verifyFixturesPage()throws Exception {

        openBrowser();

        RcbHomePage hp = new RcbHomePage(driver);

        hp.clickFixtures();

        Assert.assertFalse(driver.getCurrentUrl().isEmpty());

        closeBrowser();
    }
}