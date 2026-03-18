package stepdefinations;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DemoSiteSteps {
    WebDriver driver;
    @Given("User validate the dropdown functionality of DemoSite")
        public void homepageDemoSite9(){
        driver= new ChromeDriver();
    driver.get("https://demoqa.com/select-menu");
    }

    @And("DropdownFunctinality")
    public void dropdownfunctinality() {
       WebElement dropdownParent = driver.findElement(By.id("oldSelectMenu"));
       int count = dropdownParent.findElements(By.tagName("option")).size();
       for(int i =0; i<count; i++){
           String colour = dropdownParent.findElements(By.tagName("option")).get(i).getText();
           System.out.println(colour);
       }
    }

    @When("DropdownForElements")
    public void dropdownforelements() {
   int allelements =     driver.findElements(By.xpath("//div [@class='element-group'][1]/child::div/child::ul/child::li/child::a/child::span")).size();
System.out.println(allelements);
    for(int j = 0; j < allelements; j++)
    {
       String dropdownelementtotal = driver.findElements(By.xpath("//div [@class='element-group'][1]/child::div/child::ul/child::li/child::a/child::span")).get(j).getText();
    System.out.println(dropdownelementtotal);
    }

    }
}
