package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.RcbHomePage;
import utils.Base;

public class ShopTest extends Base {

    @Test
    public void verifyShopPage() throws Exception{

        openBrowser();

        RcbHomePage hp = new RcbHomePage(driver);

        hp.clickShop();

        Assert.assertFalse(driver.getCurrentUrl().isEmpty());

        closeBrowser();
    }
}