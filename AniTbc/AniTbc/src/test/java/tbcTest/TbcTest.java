package tbcTest;

import ge.Tbc.steps.CalculatorPageSteps;
import ge.Tbc.steps.HomePageSteps;
import ge.Tbc.steps.LoanPageSteps;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TbcTest extends baseTests.BaseTest {

        private HomePageSteps homePageSteps;
        private LoanPageSteps loanPageSteps;
        private CalculatorPageSteps calculatorPageSteps;
        private String firstValue = "";

        @BeforeClass
        public void setUpSteps() {
            homePageSteps = new HomePageSteps(getPage());
            loanPageSteps = new LoanPageSteps(getPage());
            calculatorPageSteps = new CalculatorPageSteps(getPage());

        }
    @Test
    public void AniTest() {

            homePageSteps.clickPersonalButton()
                .clickConsumerButton();

    }

    @Test
    public void AniTest1() {
            loanPageSteps.clickTermsButton();

    }

    @Test
    public void AniTest2() {
        calculatorPageSteps.enterAmount("5000")
                .enterMonthValue("12")
                .verifyResultDisplayed();

        firstValue = calculatorPageSteps.getIncrementalValue();
    }

    @Test
    public void AniTest3() {
        calculatorPageSteps.enterAmount("10000")
                .enterMonthValue("10");

        Assert.assertNotEquals(calculatorPageSteps.getIncrementalValue(), firstValue);
    }
}


