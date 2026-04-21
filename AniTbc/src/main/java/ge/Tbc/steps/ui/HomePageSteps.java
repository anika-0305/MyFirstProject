package ge.Tbc.steps.ui;

import com.microsoft.playwright.Page;
import ge.Tbc.pages.HomePage;

public class HomePageSteps extends HomePage {
    private final Page page;

    public HomePageSteps(Page page) {
        super(page);
        this.page = page;
    }

    public HomePageSteps clickPersonalButton() {
        personalButton.isVisible();
        personalButton.click();
        return this;
    }

    public HomePageSteps clickConsumerButton() {
        consumerButton.isVisible();
        consumerButton.click();
        return this;
    }

    public HomePageSteps clickMoneyTransfersButton() {
        moneyTransfersButton.isVisible();
        moneyTransfersButton.click();
        return this;
    }

   public HomePageSteps clickOffersButton() {
        offersButton.isVisible();
        offersButton.click();
        return this;
    }
}

