package utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseCode {

    public WebDriver getWebDriver(){
        WebDriver driver = new ChromeDriver();
        driver.get("https://login.salesforce.com/?locale=ca");
       // driver.get("https://www.amazon.in/?&tag=googinhydr1-21&ref=pd_sl_29i26llojo_e&adgrpid=176445329508&hvpone=&hvptwo=&hvadid=714840681044&hvpos=&hvnetw=g&hvrand=5626982662392605097&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=9303682&hvlocphy=1002216&hvtargid=kwd-381707589077&hydadcr=18660_2389251&mcid=d2ba3744e6be3e1192da9e3ea1288f42&gad_source=1");
   return driver;
    }
}
