package com.acs.vtigercrm.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.InvalidSelectorException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.google.common.io.Files;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebUtils {


	////////////////////////////////  driver variable and getter method ///////////////////////////////////////////

	private WebDriver driver;
	public WebDriver getDriver() {
		return driver;
	}
	////////////////////////////////  variable and getter method for extent report ///////////////////////////

	private ExtentTest extTest;

	public ExtentTest getExtTest() {
		return extTest;
	}

	////////////////////////////////  variable of method getPropertyValue and getter method //////////////////////////////////

	private Properties prop;

	public Properties getProp() {
		return prop;
	}
	////////////////////////////////   method for extent report /////////////////////////////////////////////

	public void createExtentTest(ExtentReports ext, String tcname ) {
		extTest=ext.createTest(tcname);
	}


	//////////////////////////////// method getPropertyValue To raed value from config.properties file ////////////

	/*
	 * Purpose      = This method will return the property value by property name fron config.propertise file 
	 * Parameters   = String propertyName 
	 * Return type  = String (property value)
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */
	public String getPropertyValue(String propertyName) {
		if(prop==null) {
			prop = new Properties();
		}

		try {
			InputStream is = new FileInputStream("config.properties");

			prop.load(is);

		} catch (IOException e) {

			e.printStackTrace();
		}
		return prop.getProperty(propertyName);

	}


	//////////////////////////////   launchBrowser method /////////////////////////////////////////////////

	/*
	 * Purpose      = launch browser
	 * Parameters   = string (key as browser)
	 * Return type  = WebDriver driver
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */
	public WebDriver launchBrowser(String browser ) {
		driver = null;
		if (browser.equalsIgnoreCase("chrome")) {
			ChromeOptions co = new ChromeOptions();
			/*
			 * co.addArguments("--headless=new");/////// for headless mode
			 * 
			 * 
			 * Map<String, Object> chromeprefs = new HashMap<>();
			 * chromeprefs.put("profile.default_content_settings.popups", 0); String
			 * downloadPath = System.getProperty("user.dir");
			 * chromeprefs.put("download.default_directory", downloadPath);
			 * chromeprefs.put("download.prompt_for_download", false);
			 * co.setExperimentalOption("prefs", chromeprefs);  /////(all line for download file by bypassing os box )
			 */
			// 3. Register authentication credentials
			/*
			 * ((HasAuthentication) driver).register( UsernameAndPassword.of("admin",
			 * "admin123") );
			 */

			driver = new ChromeDriver(co);
			//			System.out.println("Chrome Browser Launched");
			extTest.log(Status.INFO, "Chrome Browser Launched successfully");
		} else if (browser.equalsIgnoreCase("firefox")) {

			FirefoxOptions fo = new FirefoxOptions();
			fo.addArguments("--headless=new");
			driver = new FirefoxDriver(fo);
			//			System.out.println("Firefox Browser Launched");
			extTest.log(Status.INFO, "Firefox Browser Launched successfully");

		} else if (browser.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			//			System.out.println("Edge Browser Launched");
			extTest.log(Status.INFO, "Edge Browser Launched successfully");

		}

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));

		return driver;
	}



	//////////////////////////////   openUrl method ///////////////////////////////////////////////////////

	/*
	 * Purpose      = Hit the url
	 * Parameters   = (String url)
	 * Return type  = void
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */
	public void openUrl(String url) {

		driver.get(url);
		//		System.out.println(url + " opened");
		extTest.log(Status.INFO, url + " open successfully");

	}

	//////////////////////////////   searchElement method ///////////////////////////////////////////////////

	/*
	 * Purpose      = 
	 * Parameters   = 
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */
	public WebElement searchElement(String xpath) {

		WebElement we = null;
		try {
			we = driver.findElement(By.xpath(xpath));
			//			System.out.println("element found successfully");
			extTest.log(Status.INFO,"element found successfully");


		} catch (NoSuchElementException e) {
			staticWait(20);
			we = driver.findElement(By.xpath(xpath));
			extTest.log(Status.INFO,"element found successfully");

		} catch (InvalidSelectorException e) {
			//			System.out.println("xpath syntax is wrong, please check");
			extTest.log(Status.FAIL, "xpath syntax is wrong, please check");

			throw e;
		} catch (Exception e) {

			extTest.log(Status.FAIL,e);


			throw e;
		}
		return we;
	}
	//////////////////////////////searchElementMultiple method ///////////////////////////////////////////////////

	/*
	 * Purpose      = 
	 * Parameters   = 
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */
	public List<WebElement> searchElementMultiple(String xpath) {

		List<WebElement> we = null;
		try {
			we = driver.findElements(By.xpath(xpath));
			//			System.out.println("element found successfully");
			extTest.log(Status.INFO,"element found successfully");


		} catch (NoSuchElementException e) {
			staticWait(20);
			we = driver.findElements(By.xpath(xpath));
			extTest.log(Status.INFO,"element found successfully");

		} catch (InvalidSelectorException e) {
			//			System.out.println("xpath syntax is wrong, please check");
			extTest.log(Status.FAIL, "xpath syntax is wrong, please check");

			throw e;
		} catch (Exception e) {

			extTest.log(Status.FAIL,e);
			throw e;
		}
		return we;
	}

	//////////////////////////////   getAllElementsText method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method will return innertext of multiple element
	 * Parameters   = String xpath
	 * Return type  = List<String> 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public List<String> getAllElementsText(String xpath) {
		List<WebElement> list = driver.findElements(By.xpath(xpath));
		List<String> elementsTextList = new ArrayList<String>();
		for (WebElement we : list) {
			String innerText = we.getText();
			elementsTextList.add(innerText);
		}
		return elementsTextList;
	}

	//////////////////////////////   enterText in text box method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method will type value in text box
	 * Parameters   = (WebElement we, String value, String elementName)
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void type(WebElement we, String value, String elementName) {
		try {
			we.sendKeys(value);
			//			System.out.println(value + " entered in " + elementName + "textbox successfully");
			extTest.log(Status.INFO, value + " entered in " + elementName + "textbox successfully");

		} catch (ElementNotInteractableException e) {

			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("arguments[0].value='" + value + "'", we);
			//			System.out.println(value + " entered in " + elementName + " textbox successfully by javascript");
			extTest.log(Status.INFO,value + " entered in " + elementName + " textbox successfully by javascript");

		} catch (Exception e) {
			//			e.printStackTrace();
			extTest.log(Status.FAIL, e);

			throw e;
		}
	}
	//////////////////////////////   clickMultipleElements method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method will be used for click on multiple element
	 * Parameters   = (String xpath)
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void clickMultipleElements(String xpath) {
		List<WebElement> list = driver.findElements(By.xpath(xpath));
		for (WebElement we : list) {
			we.click();
			extTest.log(Status.INFO, "All element clicked successfully");
		}
	}

	//////////////////////////////   click on single element method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method will be used for click on single element
	 * Parameters   = (WebElement we, String elementName)
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void click(WebElement we, String elementName) {
		try {
			we.click();
			//			System.out.println(elementName + " clicked successfully");
			extTest.log(Status.INFO,elementName + " clicked successfully");

		} catch (ElementClickInterceptedException e) {
			jsClick(we);
			extTest.log(Status.INFO,elementName + " clicked successfully");

		} catch (ElementNotInteractableException e) {
			jsClick(we);
			extTest.log(Status.INFO, elementName + " clicked successfully");

		} catch (Exception e) {
			//			e.printStackTrace();
			extTest.log(Status.FAIL,e);

			throw e;
		}
	}

	//////////////////////////////   rightClick method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method is used to perform right click action of the mouse
	 * Parameters   = (WebElement we, String elmentName)
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void rightClick(WebElement we, String elmentName) {
		try {

			Actions actob = new Actions(driver);
			actob.contextClick(we).build().perform();
			//			System.out.println(elmentName + " right click performed successfully");
			extTest.log(Status.INFO,elmentName + " right click performed successfully");

		} catch (ElementNotInteractableException e) {


		} catch (StaleElementReferenceException e) {

		} catch (Exception e) {
		}
	}


	//////////////////////////////   doubleClick method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method is used to perform double click action of the mouse
	 * Parameters   = (WebElement we)
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void doubleClick(WebElement we) {

		Actions act = new Actions(driver);
		act.doubleClick(we).build().perform();
		//		System.out.println("double click performed successfully");
		extTest.log(Status.INFO,"double click performed successfully");

	}

	//////////////////////////////   jsClick method ///////////////////////////////////////////////////
	/*
	 * Purpose      = to click on element by JavaScripts
	 * Parameters   = (WebElement we)
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void jsClick(WebElement we) {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("arguments[0].click();", we);
	}

	//////////////////////////////   jsType method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method will type any value in the textbox by using java script
	 * Parameters   = (WebElement we, String value)
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void jsType(WebElement we, String value) {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("arguments[0].value='" + value + "'", we);
	}

	//////////////////////////////   jsScrollByAmount method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method is used for scrolling page through amount by java script
	 * Parameters   = (int x, int y)
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void jsScrollByAmount(int x, int y) {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollBy(" + x + ", " + y + ")");
	}

	//////////////////////////////   jsScrollToBottom method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method is used for page scrolling to bottom by java script
	 * Parameters   = 
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void jsScrollToBottom() {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("document.body.scrollHeight");
	}

	//////////////////////////////   jsScrollToElement method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method is used for scrolling page to an element through java script
	 * Parameters   = (WebElement we)
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void jsScrollToElement(WebElement we) {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("arguments[0].scrollIntoView(true);", we);
	}

	//////////////////////////////   ScollToElement method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method is used for scroll page to an element
	 * Parameters   = (WebElement we)
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void ScollToElement(WebElement we) {
		Actions act = new Actions(driver);
		act.scrollToElement(we).build().perform();
		//		System.out.println("page is scrolled to element successfully");
		extTest.log(Status.INFO,"page is scrolled to element successfully");

	}

	//////////////////////////////   clickByActions method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method is used for click By Actions class on an element.
	 * Parameters   = (WebElement we)
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void clickByActions(WebElement we) {
		Actions act = new Actions(driver);
		act.click(we).build().perform();
	}

	//////////////////////////////   mouseOver method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method is used for mouse over on an element.
	 * Parameters   = (WebElement we)
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void mouseOver(WebElement we) {
		Actions act = new Actions(driver);
		act.moveToElement(we).build().perform();
	}

	//////////////////////////////   switchToWindowByTitle method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method is used for switch to window by title parameters
	 * Parameters   = (String actualPageTitle)
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void switchToWindowByTitle(String actualPageTitle) {

		Set<String> handleValues = driver.getWindowHandles();
		for (String handleValue : handleValues) {
			driver.switchTo().window(handleValue);
			String currentWindowTitle = driver.getTitle();
			if (currentWindowTitle.equalsIgnoreCase(actualPageTitle)) {
				//				System.out.println("Focus switched in window - its title -" + actualPageTitle);
				extTest.log(Status.INFO,"Focus switched in window - its title -" + actualPageTitle);

				break;
			}
		}
	}

	//////////////////////////////   switchToWindowByURL method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method is used for switch To Window By URL
	 * Parameters   = (String pageUrl)
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void switchToWindowByURL(String pageUrl) {

		Set<String> handleValues = driver.getWindowHandles();
		for (String handleValue : handleValues) {
			driver.switchTo().window(handleValue);
			String currentWindowUrl = driver.getCurrentUrl();
			if (currentWindowUrl.equalsIgnoreCase(pageUrl)) {
				//				System.out.println("Focus switched to window - its url -" + pageUrl);
				extTest.log(Status.INFO,"Focus switched to window - its url -" + pageUrl);

				break;
			}
		}
	}



	//////////////////////////////   switchToFrame method  ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method is used for switch to frame
	 * Parameters   = (WebElement weFrame)
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void switchToFrame(WebElement weFrame) {
		driver.switchTo().frame(weFrame);
		//		System.out.println("sucessfully Switch to Iframe ");
		extTest.log(Status.INFO, "sucessfully Switch to Iframe ");
	}

	//////////////////////////////   switchToFrame By Index method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method is used for switch to frame by using index number
	 * Parameters   = (int index)
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void switchToFrame(int index) {
		driver.switchTo().frame(index);
		//		System.out.println("sucessfully Switch to Iframe By -" + index);
		extTest.log(Status.INFO, "sucessfully Switch to Iframe By -" + index);

	}

	//////////////////////////////   selectDropdownByVisibleText method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method is used for select Dropdown By VisibleText
	 * Parameters   = (WebElement we, String visibleTextName)
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void selectDropdownByVisibleText(WebElement we, String visibleTextName) {
		try {
			Select select = new Select(we);
			select.selectByVisibleText(visibleTextName);
			//			System.out.println("Dropdown is selected by -" + visibleTextName);
			extTest.log(Status.INFO,"Dropdown is selected by -" + visibleTextName);

		} catch (Exception e) {
			extTest.log(Status.FAIL, e);

		}
	}

	//////////////////////////////   selectDropdownByIndex method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method is used for select Dropdown By Index
	 * Parameters   = (WebElement we, int indexNumber)
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void selectDropdownByIndex(WebElement we, int indexNumber) {
		try {
			Select select = new Select(we);
			select.selectByIndex(indexNumber);
			//			System.out.println("Dropdown is selected by index no. -" + indexNumber);
			extTest.log(Status.INFO,"Dropdown is selected by index no. -" + indexNumber);


		} catch (Exception e) {
			extTest.log(Status.FAIL, e);

		}
	}

	//////////////////////////////validate Dropdown first Selected Text  ////////////////////////////////////////
	/*
	 * Purpose      = this method will validate Dropdown first Selected Text
	 * Parameters   = WebElement we, String expectedSelectedText
	 * Return type  = void
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */
	public void validateDropdownSelectedText(WebElement we, String expectedSelectedText) {
		try {
			Select select = new Select(we);
			String actualSelectedText = select.getFirstSelectedOption().getText();

			if (actualSelectedText.equalsIgnoreCase(expectedSelectedText)) {
				extTest.log(Status.PASS, 
						"✅ Dropdown validation passed. Actual: '" + actualSelectedText + "' | Expected: '" + expectedSelectedText + "'");
			} else {
				extTest.log(Status.FAIL, 
						"❌ Dropdown validation failed. Actual: '" + actualSelectedText + "' | Expected: '" + expectedSelectedText + "'");
			}

		} catch (Exception e) {
			extTest.log(Status.FAIL, "⚠️ Exception occurred while validating dropdown: ");
			e.printStackTrace();
		}
	}

	//////////////////////////////   fullScreenshot method ///////////////////////////////////////////////////
	/*
	 * Purpose      = This method will capture screenshot of full page 
	 * Parameters   = String location, String imageName
	 * Return type  = void
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void screenshotFullPage(String location, String imageName) {

		try {
			TakesScreenshot tss = (TakesScreenshot) driver;
			File sourceFile = tss.getScreenshotAs(OutputType.FILE);
			File destination = new File(location + "\\" + imageName + "Image.png");
			Files.copy(sourceFile, destination);
			//			System.out.println("full screenshot captured succesfully by name -" + imageName);
			extTest.log(Status.INFO, "full screenshot captured succesfully by name -" + imageName);

		} catch (IOException e) {
			e.printStackTrace();
			extTest.log(Status.FAIL, e);

		}
	}

	//////////////////////////////   screenshotFullPage method ///////////////////////////////////////////////////
	/*
	 * Purpose      = This method will capture screen shot of full page 
	 * Parameters   = 
	 * Return type  = String
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public String screenshotFullPage() {
		String imageCode=null;

		try {
			TakesScreenshot tss = (TakesScreenshot) driver;
			imageCode = tss.getScreenshotAs(OutputType.BASE64);

			extTest.log(Status.INFO, "full screenshot captured of page as BASE64");

		} catch (Exception e) {
			e.printStackTrace();
			extTest.log(Status.FAIL, e);
		}
		return imageCode;

	}


	//////////////////////////////   screenshotSpecilArea method ///////////////////////////////////////////////////
	/*
	 * Purpose      = This method will capture screenshot of an specific element
	 * Parameters   = (String xpath, String location, String imageName)
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void  screenshotSpecilArea(String xpath, String location, String imageName) {

		try {
			File sourceFile = driver.findElement(By.xpath(xpath)).getScreenshotAs(OutputType.FILE);

			File destination = new File(location + "\\" + imageName + "Image.png");
			Files.copy(sourceFile, destination);
			//System.out.println("specific screenshot captured succesfully by name -" + imageName);
			extTest.log(Status.INFO, "specific screenshot captured succesfully by name -" + imageName);

		} catch (Exception e) {

			//			e.getStackTrace();
			extTest.log(Status.FAIL, e);

		}

	}

	//////////////////////////////   getInnerText method ///////////////////////////////////////////////////

	/*
	 * Purpose      = This method will return InnerText of the element 
	 * Parameters   = (WebElement we) 
	 * Return type  = String
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */
	public String getInnerText(WebElement we) {
		String innerText = we.getText();
		return innerText;
	}

	//////////////////////////////validateInnerText method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method validate the innertext of element 
	 * Parameters   = (WebElement we, String expectedText) 
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void validateInnerText(WebElement we, String expectedText) {

		String actualText = we.getText();
		if (actualText.equalsIgnoreCase(expectedText)) {
			//			System.out.println("passed. actual-" + actualText + " && expected-" + expectedText);
			extTest.log(Status.PASS, "actual-" + actualText + " && expected-" + expectedText);

		} else {
			//			System.out.println("failed. actual-" + actualText + " && expected-" + expectedText);
			extTest.log(Status.FAIL, "actual-" + actualText + " && expected-" + expectedText);

		}
	}

	//////////////////////////////   getAttribute method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method will return value of any attribute of element
	 * Parameters   = (WebElement we, String attributeName)
	 * Return type  = String (attribute value)
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public String getAttribute(WebElement we, String attributeName) {
		String attrValue = we.getAttribute(attributeName);
		return attrValue;
	}

	//////////////////////////////   validateAttribute method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method validate the attribute value of element
	 * Parameters   = (WebElement we,String attributeName, String expectedAttribute)
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void validateAttribute(WebElement we,String attributeName, String expectedAttribute) {

		String actualAttribute = we.getAttribute(attributeName);
		if (actualAttribute.equalsIgnoreCase(expectedAttribute)) {
			//			System.out.println("passed. actual-" + actualAttribute + " && expected-" + expectedAttribute);
			extTest.log(Status.INFO,"actual-" + actualAttribute + " && expected-" + expectedAttribute);

		} else {
			//			System.out.println("failed. actual-" + actualAttribute + " && expected-" + expectedAttribute);
			extTest.log(Status.FAIL, "actual-" + actualAttribute + " && expected-" + expectedAttribute);

		}
	}

	//////////////////////////////   getPageTitle method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method will fetch and return page title of current page
	 * Parameters   = 
	 * Return type  = String ( Page title of current page )
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public String getPageTitle() {
		String title = driver.getTitle();
		return title;
	}

	//////////////////////////////validate the page title ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method will validate the page title with expected page title
	 * Parameters   = (String expectedTitle)
	 * Return type  = void
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void validatePageTitle(String expectedTitle) {
		try {
			String actualPageTitle = driver.getTitle();

			if (actualPageTitle.equalsIgnoreCase(expectedTitle)) {
				extTest.log(Status.PASS, 
						"✅ Page title validation passed. Actual: '" + actualPageTitle + "' | Expected: '" + expectedTitle + "'");
			} else {
				extTest.log(Status.FAIL, 
						"❌ Page title validation failed. Actual: '" + actualPageTitle + "' | Expected: '" + expectedTitle + "'");
			}

		} catch (Exception e) {
			extTest.log(Status.FAIL, "⚠️ Exception while validating page title: " + e.getMessage());
		}
	}


	//////////////////////////////   getURL method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method will fetch and return url of current page
	 * Parameters   = 
	 * Return type  = String(url of current page)
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public String getURL() {
		String url = driver.getCurrentUrl();
		return url;
	}

	//////////////////////////////   maximizeWindow method ///////////////////////////////////////////////////
	/*
	 * Purpose      = to maximize window
	 * Parameters   = 
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void maximizeWindow() {
		driver.manage().window().maximize();
	}

	//////////////////////////////   closeAllWindow method ///////////////////////////////////////////////////
	/*
	 * Purpose      = close all window
	 * Parameters   = 
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void closeAllWindow() {
		driver.quit();
	}

	//////////////////////////////   closeCurrentWindow method ///////////////////////////////////////////////////
	/*
	 * Purpose      = 
	 * Parameters   = 
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void closeCurrentWindow() {
		driver.close();
	}

	//////////////////////////////   setSize method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method will set size of an element
	 * Parameters   = (int width, int height)
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void setSize(int width, int height) {
		Dimension dim = new Dimension(width, height);
		driver.manage().window().setSize(dim);
		;
	}

	//////////////////////////////   staticWait method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method will apply static wait
	 * Parameters   = (int timeInSeconds)
	 * Return type  = void
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void staticWait(int timeInSeconds) {
		try {
			Thread.sleep(timeInSeconds * 1000);
		} catch (InterruptedException e) {

			e.printStackTrace();
			extTest.log(Status.FAIL,e);

		}
	}

	//////////////////////////////   waitForVisibility method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method will wait until an element is not visible (dynamic wait) 
	 * Parameters   = (int timeoutInSecond,WebElement we )
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void waitForVisibility(int timeoutInSecond,WebElement we ) {
		WebDriverWait wt = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSecond));
		wt.until(ExpectedConditions.visibilityOf((we)));
	}

	//////////////////////////////   waitForClickable	 method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method will wait for click element until elementToBeClickable
	 * Parameters   = WebElement we, int timeoutInSecond
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void waitForClickable(WebElement we, int timeoutInSecond) {
		WebDriverWait wt = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSecond));
		wt.until(ExpectedConditions.elementToBeClickable((we)));
	}

	//////////////////////////////   waitForDisabling method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method will wait until element is not disable 
	 * Parameters   = WebELementObject,int timeoutInSecond
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void waitForDisabling(WebElement we, int timeoutInSecond) {
		WebDriverWait wt = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSecond));
		wt.until(ExpectedConditions.not(ExpectedConditions.elementToBeClickable((we))));
	}

	//////////////////////////////   waitForText method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method will wait until text is not ToBePresentInElement
	 * Parameters   = WebElement we, int timeoutInSecond, String text
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void waitForText(WebElement we, int timeoutInSecond, String text) {
		WebDriverWait wt = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSecond));
		wt.until(ExpectedConditions.textToBePresentInElement(we, text));
	}

	//////////////////////////////   waitForInvisibility method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method will wait until the element is not invisible
	 * Parameters   = (WebElement we, int timeoutInSecond) 
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void waitForInvisibility(WebElement we, int timeoutInSecond) {
		WebDriverWait wt = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSecond));
		wt.until(ExpectedConditions.not(ExpectedConditions.visibilityOf((we))));
	}

	//////////////////////////////validate Element Is visible method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method will validate the element is visible or not
	 * Parameters   = (WebElement we)
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void validateElementIsVisible(WebElement we) {

		boolean actualStatus = we.isDisplayed();
		if (actualStatus == true) {
			System.out.println("passed. actual-" + actualStatus + " && expected- true");
			extTest.log(Status.PASS,"actual-" + actualStatus + " && expected- true");

		} else {
			//			System.out.println("failed. actual-" + actualStatus + " && expected- true");
			extTest.log(Status.FAIL,"actual-" + actualStatus + " && expected- true");

		}
	}

	//////////////////////////////validateElementIsinvisible method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method will validate the element is invisible or not
	 * Parameters   = WebELement Object
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void validateElementIsinvisible(WebElement we) {

		boolean actualStatus = we.isDisplayed();
		if (actualStatus == false) {
			//			System.out.println("passed. actual-" + actualStatus + " && expected- false");
			extTest.log(Status.PASS, "actual-" + actualStatus + " && expected- false");

		} else {
			//			System.out.println("failed. actual-" + actualStatus + " && expected- false");
			extTest.log(Status.FAIL,"actual-" + actualStatus + " && expected- false");

		}
	}


	//////////////////////////////   changePageLoadTimeout method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method will change the timeout of page loading
	 * Parameters   = (int timeoutInSecond)
	 * Return type  = 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void changePageLoadTimeout(int timeoutInSecond) {
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(timeoutInSecond));
	}

	//////////////////////////////   getElementDisplayStatus method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method will check the display status of element
	 * Parameters   = (WebElement we) 
	 * Return type  = boolean
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public boolean getElementDisplayStatus(WebElement we) {
		Dimension dim = we.getSize();
		boolean status = false;
		if (dim.getHeight() > 0 && dim.getWidth() > 0) {
			status = true;
		}
		return status;
	}


	//////////////////////////////   validateElementIsEnabled method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method will validate the element is enable or not
	 * Parameters   = (WebElement we)
	 * Return type  = String
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void validateElementIsEnabled(WebElement we) {
		try {
			boolean actualStatus = we.isEnabled();
			if (actualStatus == true) {
				//			System.out.println("passed. actual-" + actualStatus + " && expected- true");
				extTest.log(Status.PASS,"actual-" + actualStatus + " && expected- true");

			} else {
				//			System.out.println("failed. actual-" + actualStatus + " && expected- true");
				extTest.log(Status.FAIL,"actual-" + actualStatus + " && expected- true");
			}
		} catch (Exception e) {
			extTest.log(Status.FAIL, "⚠️ Exception while validating element enable state: " + e.getMessage());
		}
	}

	//////////////////////////////   validateElementIsDisabled method ///////////////////////////////////////////////////
	/*
	 * Purpose      = this method will validate the element is disable or not 
	 * Parameters   = (WebElement we)
	 * Return type  = String 
	 * Author       = Atul Yadav 
	 * Modified By  = Atul Yadav
	 * Modified Date=
	 */

	public void validateElementIsDisabled(WebElement we) {
		try {
			boolean actualStatus = we.isEnabled();
			if (actualStatus == false) {
				//			System.out.println("passed. actual-" + actualStatus + " && expected- false");
				extTest.log(Status.PASS, "passed. actual-" + actualStatus + " && expected- false");

			} else {
				//			System.out.println("failed. actual-" + actualStatus + " && expected- false");
				extTest.log(Status.FAIL,"actual-" + actualStatus + " && expected- false");

			}
		} catch (Exception e) {
			extTest.log(Status.FAIL, "⚠️ Exception while validating element disabled state: " + e.getMessage());
		}
	}



}


