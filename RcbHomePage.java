package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RcbHomePage {

    WebDriver driver;

    public RcbHomePage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath="//*[@id='block-rcbbase-main-menu']/ul/li[2]/a")
    WebElement news;

    @FindBy(xpath="//*[@id='block-rcbbase-main-menu']/ul/li[3]/a")
    WebElement rcbTv;

    @FindBy(xpath="//*[@id='block-rcbbase-main-menu']/ul/li[4]/a")
    WebElement team;

    @FindBy(xpath="//*[@id='block-rcbbase-main-menu']/ul/li[5]/a")
    WebElement fixtures;

    @FindBy(xpath="//*[@id='block-rcbbase-main-menu']/ul/li[6]/a")
    WebElement barCafe;

    @FindBy(xpath="//*[@id='block-rcbbase-main-menu']/ul/li[7]/a")
    WebElement tickets;

    @FindBy(xpath="//*[@id='block-rcbbase-main-menu']/ul/li[8]/a")
    WebElement shop;

    public void clickNews() {
        news.click();
    }

    public void clickRcbTv() {
        rcbTv.click();
    }

    public void clickTeam() {
        team.click();
    }

    public void clickFixtures() {
        fixtures.click();
    }

    public void clickBarCafe() {
        barCafe.click();
    }

    public void clickTickets() {
        tickets.click();
    }

    public void clickShop() {
        shop.click();
    }
}