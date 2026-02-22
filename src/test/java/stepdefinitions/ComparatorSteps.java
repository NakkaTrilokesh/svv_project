package stepdefinitions;

import hooks.Hooks;
import io.cucumber.java.en.*;
import pages.ComparatorPage;

public class ComparatorSteps {

    ComparatorPage page = new ComparatorPage(Hooks.driver);

    @Given("User opens comparator")
    public void open() {
        // Page already opened in Hooks
    }

    @When("User enters release results")
    public void enterResults() throws InterruptedException {

        String build1 =
                "Login PASS\n" +
                        "Payment PASS\n" +
                        "Search FAIL";

        String build2 =
                "Login FAIL\n" +
                        "Payment PASS\n" +
                        "Search PASS";

        // Enter Build 1
        page.enterBuild1(build1);
        Thread.sleep(5000);

        // Enter Build 2
        page.enterBuild2(build2);
        Thread.sleep(5000);

        // Click Compare
        page.clickCompare();
        Thread.sleep(8000);
    }

    @Then("System should display regression report")
    public void verify() {

        String result = page.getResult();

        System.out.println("===== COMPARISON RESULT =====");
        System.out.println(result);
    }
}