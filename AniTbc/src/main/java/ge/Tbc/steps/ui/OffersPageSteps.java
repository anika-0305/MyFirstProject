package ge.Tbc.steps.ui;

import com.microsoft.playwright.Page;
import ge.Tbc.pages.OffersPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class OffersPageSteps extends OffersPage {
    private final Page page;

    public OffersPageSteps(Page page) {
        super(page);
        this.page = page;
    }

    public OffersPageSteps clickReadMoreButton() {
        readMoreButton.isVisible();
        readMoreButton.click();
        return this;
    }

    public OffersPageSteps clickMastercard() {
        mastercard.click();
        return this;
    }

    public OffersPageSteps assertEmptyStateVisible() {
        resultEmptyState.isVisible();
        assertThat(resultEmptyState).containsText("შეთავაზებები არ მოიძებნა");
        return this;
    }

    public OffersPageSteps clearFilter() {
        filterBtn.click();
        return this;
    }

    public OffersPageSteps assertOffersCardVisible() {
        offerCards.nth(0).isVisible();
        return this;
    }
}
