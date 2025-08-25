package s1pac;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.Duration;
import java.util.List;

//import ch.qos.logback.core.util.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;

//import io.github.bonigarcia.wdm.WebDriverManager;


public class s1class {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\RTSLAP-PF56Q3X9\\Desktop\\Selenium\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://devftp.itank.io/water/ineer/dashboard.php");
        
        WebDriverWait wait = new WebDriverWait(driver, 10);
        driver.findElement(By.xpath("//*[@id=\"details-button\"]")).click();
        driver.findElement(By.xpath("//*[@id=\"proceed-link\"]")).click();
        
        
//        driver.findElement(By.id("username")).click();
//        driver.findElement(By.id("username")).sendKeys("admin");
//        driver.findElement(By.id("password")).click();
//        driver.findElement(By.id("password")).sendKeys("admin");
//        driver.findElement(By.xpath("/html/body/div[1]/div/div[1]/div[2]/div/div/div/form/div[3]/button")).click();
//        driver.close();
        
        
        driver.findElement(By.xpath("/html/body/div[1]/div/div[1]/div[2]/div/div/div/form/div[4]/a")).click(); 
        driver.findElement(By.id("mobileNumber")).click();
        driver.findElement(By.id("mobileNumber")).sendKeys("7305201784");
        WebElement otpElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sendOTP")));
        otpElement.click();
               
     
        LocalTime now = LocalTime.now();
        String otp = now.format(DateTimeFormatter.ofPattern("HHmm"));
        WebElement inputElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='otp']")));
        inputElement.sendKeys(otp);
           
       // driver.findElement(By.xpath("//*[@id=\"otp\"]")).sendKeys(otp);
        driver.findElement(By.id("validateOTP")).click();
        
        //Union count   
       
        WebElement unionCountElement1 = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("unionCount")));


        // Wait for table to appear
        WebDriverWait waitunion = new WebDriverWait(driver, 10);
        waitunion.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//*[@id='dev-table']/tbody/tr")));

        // Read the displayed motor details count
        WebElement unionCountElement = driver.findElement(By.id("unionCount"));
        int expectedCountunion = Integer.parseInt(unionCountElement.getText().trim());

        // Initialize actual count
        int totalRowCountunion = 0;

        // Loop through all pages
        while (true) {
            // Wait and count rows on current page
            List<WebElement> rows = driver.findElements(By.xpath("//*[@id='dev-table']/tbody/tr"));
            totalRowCountunion += rows.size();       
            // Check if "Next" button is disabled
            WebElement nextButton = driver.findElement(By.xpath("//*[@id=\"dev-table_wrapper\"]/div[1]/div[3]/div/nav/ul/li[4]"));
            String classAttribute = nextButton.getAttribute("class");            
            // Break if disabled or no next page
            if (classAttribute != null && classAttribute.contains("disabled")) {
                break;
            }
            // Click Next and wait for table update
            nextButton.click();
           // Thread.sleep(1000); // wait to load next page data
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        if (expectedCountunion == totalRowCountunion) {
            System.out.println("Union count is correct");
        } else {
            System.out.println("Union count is wrong");
        }


      
     // Click the Panchayat count card to load table
       // driver.findElement(By.id("panchayatCount")).click();
        
        
        WebDriverWait waitp = new WebDriverWait(driver, 10);
        WebElement panchayatCount = waitp.until(
                ExpectedConditions.elementToBeClickable(By.id("panchayatCount"))
            );
       // WebElement panchayatCount = driver.findElement(By.xpath("//*[@id=\"panchayatCount\"]"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", panchayatCount);


        // Wait for table to appear
        WebDriverWait wait1 = new WebDriverWait(driver, 10);
        wait1.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//*[@id='dev-table']/tbody/tr")));

        // Read the displayed Panchayat count
        WebElement panchayatCountElement = driver.findElement(By.id("panchayatCount"));
        int expectedCount = Integer.parseInt(panchayatCountElement.getText().trim());

        // Initialize actual count
        int totalRowCount = 0;

        // Loop through all pages
        while (true) {
            // Wait and count rows on current page
            List<WebElement> rows = driver.findElements(By.xpath("//*[@id='dev-table']/tbody/tr"));
            totalRowCount += rows.size();       
            // Check if "Next" button is disabled
            WebElement nextButton = driver.findElement(By.xpath("//a[text()='Next']"));
            String classAttribute = nextButton.getAttribute("class");            
            // Break if disabled or no next page
            if (classAttribute != null && classAttribute.contains("disabled")) {
                break;
            }
            // Click Next and wait for table update
            nextButton.click();
           // Thread.sleep(1000); // wait to load next page data
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        if (expectedCount == totalRowCount) {
            System.out.println("Panchayat count is correct");
        } else {
            System.out.println("Panchayat count is wrong");
        }

     // Click the Tank details count card to load table
        driver.findElement(By.id("tankCount")).click();

        // Wait for table to appear
        WebDriverWait waittank = new WebDriverWait(driver, 10);
        waittank.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//*[@id='dev-table']/tbody/tr")));

        // Read the displayed Panchayat count
        WebElement tankCountElement = driver.findElement(By.id("tankCount"));
        int expectedCounttank = Integer.parseInt(tankCountElement.getText().trim());

        // Initialize actual count
        int totalRowCounttank = 0;

        // Loop through all pages
        while (true) {
            // Wait and count rows on current page
            List<WebElement> rows = driver.findElements(By.xpath("//*[@id='dev-table']/tbody/tr"));
            totalRowCounttank += rows.size();       
            // Check if "Next" button is disabled
            WebElement nextButton = driver.findElement(By.xpath("//*[@id=\"dev-table_next\"]"));
            String classAttribute = nextButton.getAttribute("class");            
            // Break if disabled or no next page
            if (classAttribute != null && classAttribute.contains("disabled")) {
                break;
            }
            // Click Next and wait for table update
            nextButton.click();
           // Thread.sleep(1000); // wait to load next page data
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        if (expectedCounttank == totalRowCounttank) {
            System.out.println("Tank Details count is correct");
        } else {
            System.out.println("Tank Details count is wrong");
        }
        
     // Click the Motor details count card to load table
        driver.findElement(By.id("motorCount")).click();

        // Wait for table to appear
        WebDriverWait waitmotor = new WebDriverWait(driver, 10);
        waitmotor.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//*[@id='dev-table']/tbody/tr")));

        // Read the displayed motor details count
        WebElement motorCountElement = driver.findElement(By.id("motorCount"));
        int expectedCountmotor = Integer.parseInt(motorCountElement.getText().trim());

        // Initialize actual count
        int totalRowCountmotor = 0;

        // Loop through all pages
        while (true) {
            // Wait and count rows on current page
            List<WebElement> rows = driver.findElements(By.xpath("//*[@id='dev-table']/tbody/tr"));
            totalRowCountmotor += rows.size();       
            // Check if "Next" button is disabled
            WebElement nextButton = driver.findElement(By.xpath("//*[@id=\"dev-table_next\"]"));
            String classAttribute = nextButton.getAttribute("class");            
            // Break if disabled or no next page
            if (classAttribute != null && classAttribute.contains("disabled")) {
                break;
            }
            // Click Next and wait for table update
            nextButton.click();
           // Thread.sleep(1000); // wait to load next page data
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        if (expectedCountmotor == totalRowCountmotor) {
            System.out.println("Motor Details count is correct");
        } else {
            System.out.println("Motor Details count is wrong");
        }

     // Click the flowMeter count card to load table
        driver.findElement(By.id("flowMeterCount")).click();

        // Wait for table to appear
        WebDriverWait waitflowmeter = new WebDriverWait(driver, 10);
        waitflowmeter.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//*[@id='dev-table']/tbody/tr")));

        // Read the displayed motor details count
        WebElement flowmeterCountElement = driver.findElement(By.id("flowMeterCount"));
        int expectedCountflowmeter = Integer.parseInt(flowmeterCountElement.getText().trim());

        // Initialize actual count
        int totalRowCountflowmeter = 0;

        // Loop through all pages
        while (true) {
            // Wait and count rows on current page
            List<WebElement> rows = driver.findElements(By.xpath("//*[@id='dev-table']/tbody/tr"));
            totalRowCountflowmeter += rows.size();       
            // Check if "Next" button is disabled
            WebElement nextButton = driver.findElement(By.xpath("//*[@id=\"dev-table_next\"]"));
            String classAttribute = nextButton.getAttribute("class");            
            // Break if disabled or no next page
            if (classAttribute != null && classAttribute.contains("disabled")) {
                break;
            }
            // Click Next and wait for table update
            nextButton.click();
           // Thread.sleep(1000); // wait to load next page data
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        if (expectedCountflowmeter == totalRowCountflowmeter) {
            System.out.println("Flowmeter count is correct");
        } else {
            System.out.println("Flowmeter count is wrong");
        }
        
        WebElement menuElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"dash_menu\"]/img")));
        menuElement.click();
        WebElement publicElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='mySidenav']/a[2]/span")));
        publicElement.click();
   
     
//        WebDriverWait wait = new WebDriverWait(driver, 10); 
//        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"showPopup\"]")));
//        button.click();
//        
//        WebElement buttonlogout = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"logoutBtn\"]")));
//        buttonlogout.click();
        
        

	}

}
