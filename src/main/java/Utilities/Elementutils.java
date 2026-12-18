package Utilities;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchWindowException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import jakarta.mail.Folder;
import jakarta.mail.Message;
import jakarta.mail.Multipart;
import jakarta.mail.Part;
import jakarta.mail.Session;
import jakarta.mail.Store;

public class Elementutils {

	private WebDriver driver;
	private WebDriverWait wait;

	public Elementutils(WebDriver driver) {

		this.driver = driver;

		this.wait = new WebDriverWait(driver, Duration.ofSeconds(Constants.EXPLICIT_WAIT));
	}

////////////////////////////Wait////////////////////////
// Wait until element is invisible
	public boolean waitForInvisibility(By locator) {
		return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
	}

// Wait until element is clickable
	public WebElement waitForClickable(By locator) {
		return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}

// Wait until element is present
	public WebElement waitForPresence(By locator) {
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}

// Wait until element contains text
	public boolean waitForText(By locator, String text) {
		return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
	}

/////////////////////Actions///////////////////////////
//	Element CLick
	public void click(By locator) {

		wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
	}

//    SendKeys
	public void sendKeys(By locator, String value) {

		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

		element.clear();
		element.sendKeys(value);
	}

//    Getting the text from element
	public String getText(By locator) {

		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
	}

	// Clear input field
	public void clear(By locator) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).clear();
	}

	// Get attribute value
	public String getAttribute(By locator, String attribute) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getAttribute(attribute);
	}

	// Get CSS property
	public String getCssValue(By locator, String propertyName) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getCssValue(propertyName);
	}

/////////////////Validation/////////////////////////////
//    check if the element is displayed 
	public boolean isDisplayed(By locator) {

		try {
			return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();

		} catch (TimeoutException e) {
			return false;
		}

	}

	// Check whether element is enabled
	public boolean isEnabled(By locator) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isEnabled();
	}

	// Check whether element is selected (checkbox/radio)
	public boolean isSelected(By locator) {
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator)).isSelected();
	}

////////////////Dropdown////////////////////////////////

	// Select dropdown by visible text
	public void selectByVisibleText(By locator, String text) {
		Select select = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(locator)));
		select.selectByVisibleText(text);
	}

	// Select dropdown by value
	public void selectByValue(By locator, String value) {
		Select select = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(locator)));
		select.selectByValue(value);
	}

	// Select dropdown by index
	public void selectByIndex(By locator, int index) {
		Select select = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(locator)));
		select.selectByIndex(index);
	}

////////////////Windows Handling ////////////////////////////////
	// Get current window handle
	public String getCurrentWindowHandle() {
		return driver.getWindowHandle();
	}

	// Get all window handles
	public Set<String> getAllWindowHandles() {
		return driver.getWindowHandles();
	}

	// Switch to a specific window using window handle
	public void switchToWindow(String windowHandle) {
		driver.switchTo().window(windowHandle);
	}

	// Switch to the newly opened window
	public void switchToNewWindow() {
		String parentWindow = driver.getWindowHandle();

		for (String window : driver.getWindowHandles()) {
			if (!window.equals(parentWindow)) {
				driver.switchTo().window(window);
				break;
			}
		}
	}

	// Switch back to parent window
	public void switchToParentWindow(String parentWindow) {
		driver.switchTo().window(parentWindow);
	}

	// Close the current window
	public void closeCurrentWindow() {
		driver.close();
	}

	// Close all windows and quit browser
	public void closeAllWindows() {
		driver.quit();
	}

	// Get window count
	public int getWindowCount() {
		return driver.getWindowHandles().size();
	}

	// Switch to window using title
	public void switchToWindowByTitle(String title) {
		for (String window : driver.getWindowHandles()) {
			driver.switchTo().window(window);

			if (driver.getTitle().equals(title)) {
				return;
			}
		}

		throw new NoSuchWindowException("Window with title not found: " + title);
	}

	// Maximize current window
	public void maximizeWindow() {
		driver.manage().window().maximize();
	}

	// Minimize current window
	public void minimizeWindow() {
		driver.manage().window().minimize();
	}

	// Set window size
	public void setWindowSize(int width, int height) {
		driver.manage().window().setSize(new Dimension(width, height));
	}

////////////////Alert/////////////////////////

	// Accept alert
	public void acceptAlert() {
		wait.until(ExpectedConditions.alertIsPresent()).accept();
	}

	// Dismiss alert
	public void dismissAlert() {
		wait.until(ExpectedConditions.alertIsPresent()).dismiss();
	}

	// Get alert text
	public String getAlertText() {
		return wait.until(ExpectedConditions.alertIsPresent()).getText();
	}

	// Enter text into prompt alert
	public void sendKeysToAlert(String value) {
		wait.until(ExpectedConditions.alertIsPresent()).sendKeys(value);
	}

	// Check whether alert is present
	public boolean isAlertPresent() {
		try {
			wait.until(ExpectedConditions.alertIsPresent());
			return true;
		} catch (TimeoutException e) {
			return false;
		}
	}

///////////////////Js////////////////////////////
	// Scroll to element
	public void scrollToElement(By locator) {
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
	}

	// Click using JavaScript
	public void jsClick(By locator) {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
	}

/////////////////Mouse Actions///////////////////////// 

	// Move mouse to element
	public void hover(By locator) {
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

		new Actions(driver).moveToElement(element).perform();
	}

	// Double click
	public void doubleClick(By locator) {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));

		new Actions(driver).doubleClick(element).perform();
	}

	// Right click
	public void rightClick(By locator) {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));

		new Actions(driver).contextClick(element).perform();
	}

//////////////checkBox/////////////////////

	// Select checkbox only if not already selected
	public void selectCheckbox(By locator) {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));

		if (!element.isSelected()) {
			element.click();
		}
	}

	// Deselect checkbox only if selected
	public void deselectCheckbox(By locator) {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));

		if (element.isSelected()) {
			element.click();
		}
	}

////////////////////screenshot/////////////////////////////
	// Capture screenshot and save it
	public static String takeScreenshot(WebDriver driver, String screenshotName) {

		String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date(0));
		String filePath = System.getProperty("user.dir") + "/screenshots/" + screenshotName + "_" + timeStamp + ".png";

		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);

		File destination = new File(filePath);

		try {
			FileUtils.copyFile(source, destination);
		} catch (IOException e) {
			throw new RuntimeException("Failed to save screenshot", e);
		}

		return filePath;
	}

////////////////////Upload & Download/////////////////////////////
	// Upload file with visibility wait
	public void uploadFileWithWait(By locator, String filePath) {
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		element.sendKeys(filePath);
	}

	// Get downloaded file path
	public String getDownloadedFilePath(String fileName) {
		return System.getProperty("user.home") + "\\Downloads\\" + fileName;
	}

	// Check whether downloaded file exists
	public boolean isFileDownloaded(String fileName) {
		File file = new File(getDownloadedFilePath(fileName));
		return file.exists();
	}

	// Wait until downloaded file exists
	public boolean waitForFileDownload(String fileName, int timeout) {
		WebDriverWait downloadWait = new WebDriverWait(driver, Duration.ofSeconds(timeout));

		return downloadWait.until(d -> {
			File file = new File(getDownloadedFilePath(fileName));
			File tempFile = new File(getDownloadedFilePath(fileName) + ".crdownload");

			return file.exists() && !tempFile.exists();
		});
	}

	// Get downloaded file size in bytes
	public long getDownloadedFileSize(String fileName) {
		File file = new File(getDownloadedFilePath(fileName));

		if (!file.exists()) {
			throw new RuntimeException("Downloaded file not found: " + fileName);
		}

		return file.length();
	}

	// Delete downloaded file
	public boolean deleteDownloadedFile(String fileName) {
		File file = new File(getDownloadedFilePath(fileName));
		return file.exists() && file.delete();
	}

	// GetSize
	public int getSize(By locator) {

		List<WebElement> element = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));

		return element.size();
	}

	// Slider
	public void slider(By locator) {
		Actions ac = new Actions(driver);
		ac.clickAndHold(driver.findElement(locator)).moveByOffset(50, 0).release().perform();

	}

	// Move to the elements
	public void moveToTheElement(By locator) {
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		Actions ac = new Actions(driver);
		ac.moveToElement(driver.findElement(locator)).perform();

	}
	public void scrollSideBar(By locator) {
		WebElement sidebar = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView({block:'center'});", sidebar);
		
		

	}
	public String getOTP(Instant requestTime, By otpField) throws Exception {
		String email = "";
		String password = "";
		if (email == null || password == null) {
			throw new IllegalStateException("Gmail environment variables are missing");
		}

		Properties props = new Properties();
		props.put("mail.store.protocol", "imaps");
		props.put("mail.imaps.ssl.enable", "true");

		Instant since = requestTime.minusSeconds(10); // fix 2
		long deadline = System.currentTimeMillis() + 60000;
		Store store = Session.getInstance(props).getStore("imaps");

		try {
			store.connect("imap.gmail.com", 993, email, password); // fix 4

			while (System.currentTimeMillis() < deadline) {
				Folder inbox = store.getFolder("INBOX");
				inbox.open(Folder.READ_ONLY); // fix 1: reopen each time
				try {
					Message[] msgs = inbox.getMessages();
					for (int i = msgs.length - 1; i >= Math.max(0, msgs.length - 30); i--) {
						Message m = msgs[i];
						if (m.getReceivedDate() == null || m.getReceivedDate().toInstant().isBefore(since))
							continue;

						String body = getMessageBody(m).replaceAll("<[^>]*>", " "); // fix 3
						Matcher mt = Pattern.compile("\\b\\d{6}\\b").matcher(body);
						if (mt.find())
							return mt.group();
					}
				} finally {
					inbox.close(false);
				}
				Thread.sleep(3000);
			}
			throw new RuntimeException("OTP not received within 60 seconds");
		} finally {
			store.close();
		}
	}

	private static String getMessageBody(Part part) throws Exception {
		Object content = part.getContent();
		if (content instanceof String)
			return (String) content;
		if (content instanceof Multipart) {
			Multipart mp = (Multipart) content;

			StringBuilder sb = new StringBuilder();
			for (int i = 0; i < mp.getCount(); i++)
				sb.append(getMessageBody(mp.getBodyPart(i)));
			return sb.toString();
		}
		return "";
	}

}
