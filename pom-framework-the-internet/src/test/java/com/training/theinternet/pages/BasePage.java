packagecom.training.theinternet.pages;
importjava.time.Duration;
importorg.apache.logging.log4j.LogManager;
importorg.apache.logging.log4j.Logger;
importorg.openqa.selenium.By;
importorg.openqa.selenium.WebDriver;
importorg.openqa.selenium.WebElement;
importorg.openqa.selenium.support.ui.ExpectedConditions;
importorg.openqa.selenium.support.ui.WebDriverWait;
importcom.training.theinternet.core.ConfigReader;
publicclassBasePage{
privatestaticfinalLoggerlogger=LogManager.getLogger(BasePage.class);
protectedWebDriverdriver;
protectedWebDriverWaitwait;
publicBasePage(WebDriverdriver){
this.driver=driver;
this.wait=newWebDriverWait(driver,Duration.ofSeconds(ConfigReader.getLongProperty("explicitWaitSeconds")));
}
protectedvoidtype(Bylocator,Stringvalue){
logger.info("Typingvalueintoelement:{}", locator);
WebElementelement=wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
element.clear();
element.sendKeys(value);
}
protectedvoidclick(Bylocator){
logger.info("Clickingelement:{}", locator);
wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
}
protectedStringgetText(Bylocator){
	Stringtext=wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText().trim();
	logger.info("Textcapturedfrom{}is:{}", locator,text.replaceAll("\\s+",""));
	returntext;
	}
	protectedbooleanisDisplayed(Bylocator){
	try{
	returnwait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
	}catch(Exceptione){
	logger.error("Elementnotdisplayed:{}", locator);
	returnfalse;
	}
	}
	}