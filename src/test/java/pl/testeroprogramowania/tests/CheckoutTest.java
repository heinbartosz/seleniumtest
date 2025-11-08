package pl.testeroprogramowania.tests;

import org.junit.jupiter.api.Test;
import pl.testeroprogramowania.models.Customer;
import pl.testeroprogramowania.pages.HomePage;

public class CheckoutTest extends BaseTest {

    @Test
    public void checkoutTest() {
        Customer customer = new Customer();
        customer.setFirstname("Bartek");
        customer.setLastname("Kowalski");
        customer.setCompanyName("GHS");
        customer.setCountry("Poland");
        customer.setStreet("Kwiatowa 1");
        customer.setFlatNumber("22");
        customer.setZipcode("11111");
        customer.setCity("Kraków");
        customer.setPhoneNumber("987654321");
        customer.setEmailAddress("tet@test.pl");

        new HomePage(driver)
                .openShopPage()
                .openProduct("Java Selenium WebDriver")
                .addProductToCart()
                .viewCart()
                .openAddressDetails()
                .fillAddressDetails(customer,"Some random comment");

    }
}

