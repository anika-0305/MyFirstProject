package ge.Tbc.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CalculatorPage {
    public Locator amountInput, resultElement, monthInput;

    public CalculatorPage(Page page) {

        this.amountInput = page.locator(".tbcx-text-input input").nth(0);
        this.resultElement = page.locator(".tbcx-pw-calculated-info__number").nth(1);
        this.monthInput = page.locator(".tbcx-text-input input").nth(1);


    }

   }
