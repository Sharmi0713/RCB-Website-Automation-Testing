package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.RcbHomePage;
import utils.Base;

public class TicketsTest extends Base {

    @Test
    public void verifyTicketsPage() throws Exception {

        openBrowser();

        RcbHomePage hp = new RcbHomePage(driver);

        hp.clickTickets();

        Assert.assertFalse(driver.getCurrentUrl().isEmpty());

        closeBrowser();
    }
}