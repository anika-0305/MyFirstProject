package tbcTest;

import baseTest.BaseTest;
import com.microsoft.playwright.Browser;
import ge.Tbc.steps.HomePageSteps;
import ge.Tbc.steps.LoanPageSteps;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


public class Scenario5Loans extends BaseTest {

    private HomePageSteps homePageSteps;
    private LoanPageSteps loanPageSteps;


    @BeforeClass
    public void setUpSteps() {
        homePageSteps = new HomePageSteps(getPage());
        loanPageSteps = new LoanPageSteps(getPage());
    }

    @Test (priority = 1)
    public void Test() {

        homePageSteps.clickPersonalButton()
                .clickConsumerButton();

    }

    @Test (priority = 2)
    public void Test1() {
        loanPageSteps.clickTermsButton();

    }

    @Test (priority = 3)
    public void Test2() throws InterruptedException {
        loanPageSteps.clickApplyButton();
        page.url().contains("tbccredit.ge");
        //on q21 autots it takes several seconds to render the url, so i have to write sleep here
        Thread.sleep(5000);
    }

}