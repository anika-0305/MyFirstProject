package tbcTest;


import ge.Tbc.steps.HomePageSteps;
import ge.Tbc.steps.MoneyTransfersPageSteps;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Scenario2MoneyTransfers extends baseTests.BaseTest {

    private HomePageSteps homePageSteps;
    private MoneyTransfersPageSteps moneyTransfersPageSteps;
    private String firstValue = "";

    @BeforeClass
    public void setUpSteps() {
        homePageSteps = new HomePageSteps(getPage());
        moneyTransfersPageSteps = new MoneyTransfersPageSteps(getPage());

    }

    @Test(priority = 1)
    public void AniTest() {

        homePageSteps.clickPersonalButton()
                .clickMoneyTransfersButton();

    }

    @Test(priority = 2)
    public void AniTest1() {
        moneyTransfersPageSteps.clickRemittanceFreeCalculationButton();

    }

    @Test(priority = 3)
    public void AniTest2() {
        moneyTransfersPageSteps.enterAmount("1000")
                .verifyResultDisplayed();

    }

    @Test(priority = 4)
    public void AniTest3() {
        moneyTransfersPageSteps.clickfirstDropdown()
                .clickSelectCurrency()
                .verifyResultDisplayed();

    }

    @Test(priority = 5)
    public void AniTest4() {
        moneyTransfersPageSteps.clickSecondDropdown()
                .clickSelectCountry()
                .verifyResultDisplayed();

    }

}

