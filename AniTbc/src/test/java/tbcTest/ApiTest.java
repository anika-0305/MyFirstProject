package tbcTest;
import baseTest.BaseTest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.microsoft.playwright.Locator;
import ge.Tbc.pages.MoneyTransfersPage;
import ge.Tbc.steps.api.MoneyTransfersApiSteps;
import ge.Tbc.steps.ui.HomePageSteps;
import ge.Tbc.steps.ui.MoneyTransfersPageSteps;
import models.MoneyTrasferSegment;
import org.testng.Assert;
import org.testng.annotations.*;

public class ApiTest extends BaseTest {
    private MoneyTransfersPage moneyTransfersPage;
    private HomePageSteps homePageSteps;
    private MoneyTransfersPageSteps moneyTransfersPageSteps;
    public MoneyTransfersApiSteps apiSteps = new MoneyTransfersApiSteps();
    public MoneyTrasferSegment[] mtList;

    @BeforeClass
    public void setupStep() {
        moneyTransfersPage = new MoneyTransfersPage(getPage());
        homePageSteps = new HomePageSteps(getPage());
        moneyTransfersPageSteps = new MoneyTransfersPageSteps(getPage());
        apiSteps.getSystem();
    }

    @Test(priority = 1)
    public void validateSystemEndpoint() throws JsonProcessingException {
        apiSteps
                .checkStatusCode()
                .assertResponseFields();

        mtList = apiSteps.deserializeResponse();
    }

    @Test(priority = 2)
    public void goToMoneyTransfers() {
        homePageSteps.clickPersonalButton()
                .clickMoneyTransfersButton();
    }

    @Test(priority = 3)
    public void validateMoneyTransferNames() {
        for (MoneyTrasferSegment moneyTrasferSegment : mtList) {
            getPage().locator(moneyTrasferSegment.getMtSystem()).isVisible();
        }
    }

    @Test(priority = 4)
    public void assertCurrencies() {
        for (MoneyTrasferSegment segment : mtList) {
            String formattedCurrencies = String.join("/", segment.getCurrencies());

            String expectedText = "currency - " + formattedCurrencies;

            String uiText = moneyTransfersPage.currencyList
                    .filter(new Locator.FilterOptions().setHasText(segment.getName()))
                    .locator(".tbcx-pw-card__caption")
                    .innerText();

            Assert.assertEquals(uiText.trim(), expectedText, "Currency mismatch for " + segment.getName());
        }
    }

    @AfterClass
    public void after() {
        apiSteps.clearCache();
    }
}
