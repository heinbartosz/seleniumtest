package pl.testeroprogramowania.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;
import pl.testeroprogramowania.pages.HomePage;

public class RegisterTest extends BaseTest {

    @Test
    public void registerUserTest() {
        int random = (int) (Math.random() * 1000);


        WebElement dashboardLink = new HomePage(driver)
                .openMyAccountPage()
                .registerUserValidData("kowalskiadam" + random + "@gmail.com", "Mojehaslo1234!")
                .getDashboardLink();

        Assertions.assertEquals(dashboardLink.getText(), "Dashboard");
    }


    @Test
    public void registerUserWithSameEmailTest() {

        WebElement error = new HomePage(driver)
                .openMyAccountPage()
                .registerUserInvalidData("kowalskiadam@gmail.com", "Mojehaslo1234!")
                .getError();

        Assertions.assertTrue(error.getText().contains("An account is already registered with your email address. Please log in."));
    }
}
