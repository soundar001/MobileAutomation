import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import io.appium.java_client.AppiumDriver;
import java.time.Duration;
import java.util.Arrays;

public class learningReference {

    public AppiumDriver driver;
    

    // 1. Setup Desired Capabilities
    public static DesiredCapabilities capabilitySetup() {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("appium:deviceName", "emulator-5554");
        capabilities.setCapability("platformName", "android");
        capabilities.setCapability("appium:automationName", "UIAutomator2");
        capabilities.setCapability("appium:platformVersion", "16");
        capabilities.setCapability("appium:appPackage", "com.omr_branch");
        capabilities.setCapability("appium:appActivity", "com.omr_branch.MainActivity");
        capabilities.setCapability("appium:autoGrantPermissions", true);
        capabilities.setCapability("appium:disableIdLocatorAutocompletion", true);
        return capabilities; // ✅ Return capabilities for reuse
    }

    // 2. Start Appium Session
    public AppiumDriver appiumSetup() {
        driver = new AppiumDriver(capabilitySetup());
        return driver; // ✅ Return driver for use in next steps
    }

    // 3. Login to the App
    public boolean loginToApp() {
        try {
            driver.findElement(By.xpath("//*[@text='Email Address']")).sendKeys("soundar813@gmail.com");
            driver.findElement(By.xpath("//*[@text='Password']")).sendKeys("Soundar@123");
            driver.findElement(By.xpath("//android.widget.TextView[@text='Login']")).click();
            return true; // ✅ Return success/failure
        } catch (Exception e) {
            System.out.println("Login failed: " + e.getMessage());
            return false;
        }
    }

    // 4. Scroll from bottom to top
    public boolean scroll(RemoteWebDriver driver) {
        try {
            Thread.sleep(2000);
            Dimension size = driver.manage().window().getSize();
            int height = size.getHeight();
            int width = size.getWidth();

            int startY = (int) (height * 0.8);
            int endY = (int) (height * 0.1);
            int centerX = (int) (width * 0.5);

            PointerInput input = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
            Sequence sequence = new Sequence(input, 1);
            sequence.addAction(input.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), centerX, startY));
            sequence.addAction(input.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            sequence.addAction(input.createPointerMove(Duration.ofSeconds(1), PointerInput.Origin.viewport(), centerX, endY));
            sequence.addAction(input.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

            driver.perform(Arrays.asList(sequence));
            Thread.sleep(1000);
            return true;
        } catch (Exception e) {
            System.out.println("Scroll failed: " + e.getMessage());
            return false;
        }
    }

    // 5. Fill Search Hotel Form
    public boolean searchHotel() {
        try {
        	
            System.out.println(driver.findElement(By.xpath("//android.widget.TextView[@resource-id='search_explore_hotel']")).getText());

            driver.findElement(By.xpath("//android.widget.TextView[@text='Select State']")).click();
            driver.findElement(By.xpath("//android.widget.TextView[@text='Karnataka']")).click();

            driver.findElement(By.xpath("//android.widget.TextView[@text='Select City']")).click();
            driver.findElement(By.xpath("//android.widget.TextView[@text='Mangalore']")).click();

            WebElement selRoomTypeDD = driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='search_room_type_container']/android.view.ViewGroup"));
            selRoomTypeDD.click();
            driver.findElement(By.xpath("//android.widget.TextView[@text='Standard']")).click();
            selRoomTypeDD.click();
            driver.findElement(By.xpath("//android.widget.TextView[@text='Suite']")).click();

            driver.findElement(By.xpath("//android.widget.EditText[@content-desc='search_select_checkin']")).click();
            driver.findElement(By.xpath("//android.view.View[@content-desc='22 October 2025']")).click();
            driver.findElement(By.xpath("//android.widget.Button[@resource-id='android:id/button1']")).click();

            driver.findElement(By.xpath("//android.widget.EditText[@content-desc='search_select_checkout']")).click();
            driver.findElement(By.xpath("//android.view.View[@content-desc='23 October 2025']")).click();
            driver.findElement(By.xpath("//android.widget.Button[@resource-id='android:id/button1']")).click();

            driver.findElement(By.xpath("//android.widget.TextView[@text='No. Of Room']")).click();
            driver.findElement(By.xpath("//android.widget.TextView[@text='2-Two']")).click();

            driver.findElement(By.xpath("//android.widget.TextView[@text='No. Of Adults']")).click();
            driver.findElement(By.xpath("//android.widget.TextView[@text='2-Two']")).click();

            driver.findElement(By.xpath("//android.widget.EditText[@content-desc='search_no_of_children']")).sendKeys("3");
            driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='search_button']")).click();

            return true;
        } catch (Exception e) {
            System.out.println("Search hotel failed: " + e.getMessage());
            return false;
        }
    }

    // 6. Select Hotel and Book
    public String bookHotel() {
        try {
        	Thread.sleep(2000);
            scroll(driver);
            scroll(driver);
            String hotelName = driver.findElement(By.xpath("//android.widget.TextView[@resource-id='hotel_name']")).getText();
            String hotelPrice = driver.findElement(By.xpath("//android.widget.TextView[@resource-id='hotel_price_with_tax' and @text='$ 3,540']")).getText();

            System.out.println("Your Hotel Name is: " + hotelName);
            System.out.println("Price: " + hotelPrice);

            driver.findElement(By.xpath("(//android.view.ViewGroup[@resource-id='hotel_continue_button'])[2]")).click();
            driver.findElement(By.xpath("//android.widget.Button[@resource-id='android:id/button2']")).click();

            driver.findElement(By.xpath("(//android.view.ViewGroup[@resource-id='book_hotel_booking_for'])[1]/android.widget.ImageView")).click();

            driver.findElement(By.xpath("//android.widget.TextView[@text='Select Salutation']")).click();
            driver.findElement(By.xpath("//android.widget.TextView[@text='Mr.']")).click();

            driver.findElement(By.xpath("//android.widget.EditText[@content-desc='book_hotel_first_name']")).sendKeys("Soundara");
            driver.findElement(By.xpath("//android.widget.EditText[@content-desc='book_hotel_last_name']")).sendKeys("Rajan");
            driver.findElement(By.xpath("//android.widget.EditText[@content-desc='book_hotel_mobile_no']")).sendKeys("9123523237");
            driver.findElement(By.xpath("//android.widget.EditText[@content-desc='book_hotel_email']")).sendKeys("soundar813@gmail.com");

            driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='book_hotel_next_button']")).click();

            Thread.sleep(2000);
            driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='filter_option_smoking']")).click();
            driver.findElement(By.xpath("//android.widget.TextView[@text='Next']")).click();

            Thread.sleep(5000);
            return hotelName; // ✅ Return booked hotel name
        } catch (Exception e) {
            System.out.println("Booking failed: " + e.getMessage());
            return null;
        }
    }

    // 7. Perform Payment
    public boolean makePayment() {
        try {
        	Thread.sleep(5000);
            driver.findElement(By.xpath("//android.widget.TextView[@text='Credit/Debit/ATM Card']")).click();
            driver.findElement(By.xpath("//android.view.View[@resource-id='payment_type']")).click();
            driver.findElement(By.xpath("//android.widget.CheckedTextView[@resource-id='android:id/text1' and @text='Debit Card']")).click();

            driver.findElement(By.xpath("//android.view.View[@resource-id='card_type']")).click();
            driver.findElement(By.xpath("//android.widget.CheckedTextView[@resource-id='android:id/text1' and @text='Visa']")).click();

            driver.findElement(By.xpath("//android.widget.EditText[@resource-id='card_no']")).sendKeys("5555555555552222");
            driver.findElement(By.xpath("//android.widget.EditText[@resource-id='card_name']")).sendKeys("Soundara Rajan");

            driver.findElement(By.xpath("//android.view.View[@resource-id='card_month']")).click();
            driver.findElement(By.xpath("//android.widget.CheckedTextView[@resource-id='android:id/text1' and @text='October']")).click();

            driver.findElement(By.xpath("//android.widget.EditText[@resource-id='cvv']")).sendKeys("123");

            driver.findElement(By.xpath("//android.widget.Button[@resource-id='submitBtn']")).click();
            Thread.sleep(10000);
            return true;
        } catch (Exception e) {
            System.out.println("Payment failed: " + e.getMessage());
            return false;
        }
    }

    // 8. Confirm Booking
    public String confirmBooking() {
        try {
        	Thread.sleep(5000);
            String booking = driver.findElement(By.xpath("//android.widget.TextView[contains(@text, 'Booking is Confirmed')]")).getText();
            String bookedHotel = driver.findElement(By.xpath("//android.widget.TextView[contains(@text, 'is booked!')]")).getText();

            System.out.println("Booking Confirmation: " + booking);
            System.out.println("Hotel Booked: " + bookedHotel);

            driver.findElement(By.xpath("//android.widget.TextView[@text='My Booking']")).click();

            return booking; // ✅ Return confirmation message
        } catch (Exception e) {
            System.out.println("Booking confirmation failed: " + e.getMessage());
            return null;
        }
    }

    // 9. Cleanup
    public boolean quitApp() {
        try {
            driver.quit();
            return true;
        } catch (Exception e) {
            System.out.println("Quit failed: " + e.getMessage());
            return false;
        }
    }
}
