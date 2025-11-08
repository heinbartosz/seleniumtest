package pl.testeroprogramowania.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import pl.testeroprogramowania.models.Customer;

public class AddressDetailsPage {

    @FindBy(id = "billing_first_name")
    private WebElement firstNameInput;

    @FindBy(id = "billing_last_name")
    private WebElement lastNameInput;

    @FindBy(id = "billing_company")
    private WebElement companyNameInput;

    @FindBy(id = "billing_country")
    private WebElement countrySelector;

    @FindBy(id = "billing_address_1")
    private WebElement billingAddressInput;

    @FindBy(id = "billing_postcode")
    private WebElement postcodeInput;

    @FindBy(id = "billing_city")
    private WebElement townInput;

    @FindBy(id = "billing_phone")
    private WebElement phoneInput;

    @FindBy(id = "billing_email")
    private WebElement emailInput;

    @FindBy(id = "order_comments")
    private WebElement orderCommentInput;

    @FindBy(id = "place_order")
    private WebElement placeOrderButton;

    private WebDriver driver;

    public AddressDetailsPage (WebDriver driver) {
        PageFactory.initElements(driver, this);
        this.driver = driver;
    }

    public OrderDetailsPage fillAddressDetails (Customer customer, String comments) {
        firstNameInput.sendKeys(customer.getFirstname());
        lastNameInput.sendKeys(customer.getLastname());
        companyNameInput.sendKeys(customer.getCompanyName());
        Select countrySelect = new Select(countrySelector);
        countrySelect.selectByVisibleText(customer.getCountry());
        billingAddressInput.sendKeys(String.format("%s %s",customer.getStreet(),customer.getFlatNumber()));
        postcodeInput.sendKeys(customer.getZipcode());
        townInput.sendKeys(customer.getCity());
        phoneInput.sendKeys(customer.getPhoneNumber());
        emailInput.sendKeys(customer.getEmailAddress());
        orderCommentInput.sendKeys(comments);
        placeOrderButton.click();
        return new OrderDetailsPage(driver);
    }
}
