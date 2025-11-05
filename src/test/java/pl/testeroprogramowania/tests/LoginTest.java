package pl.testeroprogramowania.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;
import pl.testeroprogramowania.pages.HomePage;

public class LoginTest extends BaseTest {

    @Test
    public void loginTest() {

        WebElement dashboardLink = new HomePage(driver)
                .openMyAccountPage()
                .logInValidData("kowalskiadam@gmail.com", "Mojehaslo1234!")
                .getDashboardLink();

        Assertions.assertEquals(dashboardLink.getText(), "Dashboard");
    }


    @Test
    public void logInWithSameEmailTest() {

        WebElement error = new HomePage(driver)
                .openMyAccountPage()
                .logInInvalidData("kowalskiadam1213123@gmail.com", "Mojehaslo1234!").getError();

        Assertions.assertTrue(error.getText().contains(": Incorrect username or password."));
    }
}
