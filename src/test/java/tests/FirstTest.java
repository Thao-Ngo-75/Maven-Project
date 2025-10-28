package tests;

import base.BaseTest;
import org.testng.annotations.Test;

public class FirstTest extends BaseTest {

    @Test
    public void testOpenGoogle() throws InterruptedException {
        driver.get("https://www.google.com");
        Thread.sleep(2000); // dừng 2 giây để thấy Chrome mở
    }
}
