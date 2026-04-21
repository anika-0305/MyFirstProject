package tbcTest;


import baseTest.BaseTest;
import ge.Tbc.steps.ui.HomePageSteps;
import ge.Tbc.steps.ui.OffersPageSteps;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Scenario4OffersList extends BaseTest {

    private HomePageSteps homePageSteps;
    private OffersPageSteps offersPageSteps;


    @BeforeClass
    public void setUpSteps() {
        homePageSteps = new HomePageSteps(getPage());
        offersPageSteps = new OffersPageSteps(getPage());
    }

    @Test(priority = 1)
    public void Test() {
        homePageSteps.clickPersonalButton()
                .clickOffersButton();
        offersPageSteps.clickReadMoreButton();
    }

    @Test(priority = 2)
    public  void Test2() {
        offersPageSteps.clickMastercard();
    }

    @Test(priority = 3)
    public  void Test3() {
        offersPageSteps.assertEmptyStateVisible();
    }

    @Test(priority = 4)
    public  void Test4() {
        offersPageSteps.clearFilter();
    }

    @Test(priority = 5)
    public  void Test5() {
        offersPageSteps.assertOffersCardVisible();
    }
}
