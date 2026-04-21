package ge.Tbc.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import ge.Tbc.data.Constants;

public class MoneyTransfersPage {
    public Locator remittanceFreeCalculationButton, amountInput, firstDropdown,selectCurrency, secondDropDown,
            selectCountry, resultElement, currencyList;

    public MoneyTransfersPage(Page page) {

        Object name;
        this.remittanceFreeCalculationButton = page.getByText("გზავნილის გაგზავნის საკომისიო").nth(0);
        this.amountInput = page.locator("tbcx-input-with-selector input");

        this.firstDropdown = page.locator(".tbcx-popover-state-icon").nth(0);
        this.selectCurrency = page.locator(".tbcx-dropdown-popover-item__title-container").nth(3);
        this.secondDropDown = page.locator(".tbcx-popover-state-icon").nth(1);
        this.selectCountry = page.getByText("საბერძნეთი").nth(0);
        this.resultElement = page.locator(".tbcx-pw-money-transfer-system-card").nth(7);
        this.currencyList = page.locator(".tbcx-pw-money-transfer-system-card");
    }
}

