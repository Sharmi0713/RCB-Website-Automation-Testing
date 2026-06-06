package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import utils.Base;

public class RefreshTest extends Base {

    @Test
    public void verifyRefresh() throws Exception{

        openBrowser();

        String titleBefore = driver.getTitle();

        driver.navigate().refresh();

        String titleAfter = driver.getTitle();

        Assert.assertEquals(titleAfter, titleBefore);

        closeBrowser();
    }
}
