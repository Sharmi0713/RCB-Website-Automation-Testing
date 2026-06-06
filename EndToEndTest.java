package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.RcbHomePage;
import utils.Base;

public class EndToEndTest extends Base {

    @Test
    public void verifyEndToEndFlow() throws Exception{

        openBrowser();

        RcbHomePage hp = new RcbHomePage(driver);

        hp.clickNews();
        driver.navigate().back();
        Thread.sleep(2000);

        hp.clickTeam();
        driver.navigate().back();
        Thread.sleep(2000);

        hp.clickFixtures();
        driver.navigate().back();
        Thread.sleep(2000);

        hp.clickShop();

        Assert.assertFalse(driver.getCurrentUrl().isEmpty());

        closeBrowser();
    }
}