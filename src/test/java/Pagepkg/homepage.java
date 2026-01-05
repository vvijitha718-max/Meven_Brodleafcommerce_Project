package Pagepkg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class homepage {
	
		//registration elements
		
		WebDriver driver;
	   @FindBy(linkText = "LOGIN")
	   WebElement loginlink;
		
		@FindBy(id="customer.emailAddress")
		WebElement email;
		
		@FindBy(id="customer.firstName")
		WebElement firstname;
		
		@FindBy(id="customer.lastName")
		WebElement lastname;
		
		@FindBy(xpath="//div[@id='register']//input[@id='password']")
		WebElement pswd;
		
		@FindBy(id="passwordConfirm")
		WebElement confirmpswd;
		
		@FindBy(xpath="//*[@id=\"registrationForm\"]/button")
		WebElement submit;

		//login elements
		
		@FindBy(name = "username")
	    WebElement loginemail;

		@FindBy(name = "password")
		WebElement loginpswd;

		@FindBy(xpath = "//button[@class='btn btn-primary pull-right']")
		WebElement login;
		
		//click all links
		@FindBy(linkText = "HOT SAUCES")
		WebElement hotsauces;
		
		@FindBy(linkText = "MERCHANDISE")
		WebElement merchandise;
		
		@FindBy(linkText = "Mens")
		WebElement mens;
		
		@FindBy(linkText = "Womens")
		WebElement womens;
		
		@FindBy(linkText = "CLEARANCE")
		WebElement clearence;
		
		@FindBy(linkText = "GIFT CARDS")
		WebElement giftcards;
		
		//search
		//@FindBy(name = "q")
		//WebElement search;
		
		//sort elements
		@FindBy(xpath= "//*[@id=\"sort\"]/div/a/b")
		WebElement dropdownbtn;

		@FindBy(xpath= "//*[@id=\"heading1\"]/a/i")
		WebElement price;
		
		//@FindBy(xpath= "//*[@id=\"collapse1\"]/div/div[1]/label/span/span")
	//	WebElement pricecheckbox;
		
		//product
		
		@FindBy(xpath="//*[@id=\"left-nav\"]/ul/li[1]/a/span")
		WebElement Home;
		
		@FindBy(xpath= "/html/body/div/div/div[2]/div[2]/div[3]/div/a/div")
		WebElement product;
		
		//@FindBy(xpath= "//*[@id=\"product_content\"]/div[2]/div[3]/div[2]/div/a[2]/div")
		//WebElement radio;
		
		//@FindBy(xpath= "//*[@id=\"product_content\"]/div[2]/div[3]/div[3]/div/select")
		//WebElement sizeselect;
		
	    @FindBy(name = "itemAttributes[null]")
		WebElement personalizedname;
	  
	    @FindBy(xpath = "//*[@id=\"product-main-button-panel\"]/div[1]/button")
		WebElement addtocart;
	    
	    //carticon
	  
	    @FindBy(xpath = "//*[@id=\"sectionsNav\"]/div/div[1]/ul[2]/li[4]/a")
	   	WebElement carticon;
	    
	    @FindBy(xpath = "//*[@id=\"sectionsNav\"]/div/div[1]/ul[2]/li[4]/ul/li[3]/a")
	   	WebElement viewcart;
	     
	     //checkout
	    @FindBy(xpath = "//*[@id=\"cart\"]/div[3]/div[1]/div[2]/div[5]/div[1]/a/i")
	   	WebElement checkout;
	    
	    @FindBy(name = "address.fullName")
	   	WebElement checkoutname;
	  
	    @FindBy(name = "address.addressLine1")
	   	WebElement checkoutaddress;
	  
	    @FindBy(name = "address.city")
	   	WebElement checkoutcity;
	   
	    @FindBy(name = "address.stateProvinceRegion")
	   	WebElement checkoutstate;
	    
	    @FindBy(name = "address.postalCode")
	   	WebElement checkoutpostalcode;
	   
	    @FindBy(id = "phonePrimary")
	   	WebElement checkoutphone;
	  
	    @FindBy(css  = ".radio:nth-child(2) .circle")
	   	WebElement checkoutradiobtn;
	    
	    @FindBy(css= ".checkbox-material:nth-child(3) > .check")
	   	WebElement checkoutcheckbox;
	   
	    @FindBy(xpath = "/html/body/div[2]/div/div/div[2]/div/div[1]/div[2]/div[2]/a/span")
	   	WebElement checkoutcontinue;
	    //wishlist
	    @FindBy(xpath = "//*[@id=\"product_content\"]/div[2]/div[4]/div[2]/div[2]/form/button/i")
	   	WebElement wishlistbtn;
	    //account section
	    @FindBy(xpath = "//*[@id=\"sectionsNav\"]/div/div[1]/ul[2]/li[1]/a")
	   	WebElement account;
	   
	    @FindBy(xpath = "//*[@id=\"sectionsNav\"]/div/div[1]/ul[2]/li[1]/ul/li[1]/a")
	   	WebElement myprofile;
	   
	   @FindBy(xpath = "//*[@id=\"account-menu-collapsable\"]/ul/li[2]/a")
	   	WebElement chnagepswd;
	   
	   @FindBy(id = "currentPassword")
	  	WebElement currentepswd;
	   
	   @FindBy(id = "newPassword")
	 	WebElement newpswd;
	   
	   @FindBy(id = "newPasswordConfirm")
		WebElement newpswdconfirm;
	   
	  @FindBy(xpath = "//*[@id=\"content\"]/div/div/div/div[2]/div/div/form/div[4]/button")
	  	WebElement pswdsubmit;
	 
	   @FindBy(xpath = " //*[@id=\"account-menu-collapsable\"]/ul/li[3]/a")
	 	WebElement vieworder;
	 
	   @FindBy(xpath = "//*[@id=\"account-menu-collapsable\"]/ul/li[4]/a")
		WebElement mngwishlist;
	   
	   @FindBy(xpath = "//*[@id=\"account-menu-collapsable\"]/ul/li[5]/a")
		WebElement mngaddress;

	   @FindBy(xpath = " //*[@id=\"account-menu-collapsable\"]/ul/li[6]/a")
	  	WebElement mngpayments;
	   
	   @FindBy(xpath = "//*[@id=\"account-menu-collapsable\"]/ul/li[7]/a")
	 	WebElement giftcardcredit;
	 
	   @FindBy(xpath = "//*[@id=\"account-menu-collapsable\"]/ul/li[7]/a")
		WebElement radeemgiftcard;
	   
	   @FindBy(xpath = "//*[@id=\"sectionsNav\"]/div/div[1]/ul[2]/li[3]/a/img")
		WebElement languagedropdown;

	   @FindBy(xpath = "//*[@id=\"sectionsNav\"]/div/div[1]/ul[2]/li[3]/ul/li[5]/a")
		WebElement french;
	 
	   @FindBy(xpath = "//*[@id=\"sectionsNav\"]/div/div[1]/ul[2]/li[3]/ul/li[4]/a")
	  	WebElement spain;

	   @FindBy(xpath = "//*[@id=\"sectionsNav\"]/div/div[1]/ul[2]/li[3]/ul/li[3]/a")
	 	WebElement mexico;
	 
	   @FindBy(xpath = "//*[@id=\"sectionsNav\"]/div/div[1]/ul[2]/li[3]/ul/li[2]/a")
		WebElement uk;
	   
	   @FindBy(xpath ="//*[@id=\"sectionsNav\"]/div/div[1]/ul[2]/li[3]/ul/li[1]/a")
	   WebElement English;
	   
	   @FindBy(xpath ="/html/body/footer/div[1]/nav/ul/li[1]/a/span")
	   WebElement aboutus; 
	   
	   @FindBy(xpath =" /html/body/footer/div[1]/nav/ul/li[2]/a/span")
	   WebElement contact;
	   
	   @FindBy(name = "name")
	  	WebElement contactname;
	   
	   @FindBy(name = "emailAddress")
	 	WebElement contactemail;
	   
	   @FindBy(name = "comments")
		WebElement comments;
	   
	   @FindBy(xpath ="/html/body/footer/div[1]/nav/ul/li[3]/a/span")
	   WebElement privacypolicy;
	   
	   @FindBy(xpath ="//*[@id=\"contact-us-form\"]/div[4]/button")
	   WebElement  contactsubmit;

	   @FindBy(xpath ="//*[@id=\"contact-us-success\"]/a")
	   WebElement  returntohome;
	 //*[@id="contact-us-success"]/a
	   
	   
	   @FindBy(xpath="//*[@id=\"sectionsNav\"]/div/div[2]/a/img")
		WebElement logo;
	   
	   
	   @FindBy(xpath="//*[@id=\"sectionsNav\"]/div/div[1]/ul[2]/li[1]/a")
	  	WebElement accountdropdown;
	   
	   @FindBy(xpath="//*[@id=\"sectionsNav\"]/div/div[1]/ul[2]/li[1]/ul/li[2]/a")
	 	WebElement logout;
	   
	 


	   
	   
		public homepage (WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		
		public void titlecheck() {
			String expectedTitle="Heat Clinic";
			String actualTitle=driver.getTitle();
			System.out.println("Actual Title" +actualTitle);
			
			if(expectedTitle.equalsIgnoreCase(actualTitle))
			{
				System.out.println("PASS");
			}else {
				System.out.println("FAIL");
			}
		}
		public void logodisplayed() {
			if (login.isDisplayed() && login.isEnabled()) {
	            System.out.println(" The logo is displayed and clickable!");
	        } else {
	            System.out.println(" The logo  is either not displayed or not clickable!");
	        }

		}
		public void currenturlcheck() {
		String currenturl = driver.getCurrentUrl();  // ✅ assign the current URL from the browser
	    String expectedurl = "https://demo.broadleafcommerce.org/";  

	    if (currenturl.equals(expectedurl)) {
	        System.out.println("PASS");
	    } else {
	        System.out.println("FAIL");
	        System.out.println("Expected: " + expectedurl);
	        System.out.println("Actual: " + currenturl);
	    }
		}
		public void textcontains() {
			String src=driver.getPageSource();
			String exp="men";
			if(src.contains(exp)) {
				System.out.println("PASS: Text is contains");
			}else {
				System.out.println("FAIL: Text is not contains");
			}
		}

		//registration
		public void loginlink() {
			loginlink.click();
		}
		public void inputValues(String email,String FN,String LN,String pwd, String conpwd){
			this.email.sendKeys(email);
			firstname.sendKeys(FN);
			lastname.sendKeys(LN);
			pswd.sendKeys(pwd);
			confirmpswd.sendKeys(conpwd);
		}
		public void submit() {
			submit.click();
		}
		
		public void logininput(String mail,String password) {
			loginemail.sendKeys(mail);
			loginpswd.sendKeys(password);
			}
		public void login() {
			login.click();
		}
		//links working 
		public void AllLinks() throws InterruptedException {
			hotsauces.click();
			Thread.sleep(2000);
			Actions actions = new Actions(driver);
		    actions.moveToElement(merchandise).perform();
		    mens.click();

		   

		    // Hover again and click Women
		    actions.moveToElement(merchandise).perform();
		    womens.click();
		    Thread.sleep(2000);
			 clearence.click();
			 Thread.sleep(2000);
			 giftcards.click();
			 Thread.sleep(2000);
			 JavascriptExecutor js = (JavascriptExecutor) driver;
			 js.executeScript("window.scrollBy(0, document.body.scrollHeight)");
			 Thread.sleep(2000);
			 aboutus.click();
			 Thread.sleep(2000);
			 driver.navigate().back();
			 Thread.sleep(2000);
			 contact.click();
			 Thread.sleep(2000);
			 driver.navigate().back();
			 Thread.sleep(2000);
			 privacypolicy.click();
		}
		//search
		public void search() throws InterruptedException {
			//search.sendKeys("men",Keys.ENTER);
		}
		//sort
		//public void sort() throws InterruptedException {
			//dropdownbtn.click();
			//Thread.sleep(2000);
		    //driver.findElement(By.xpath("//a[text()='Name: A to Z']")).click();
		    //Thread.sleep(2000);
			//price.click();
			//Thread.sleep(2000);
			//if (!pricecheckbox.isSelected()) {
			//    pricecheckbox.click();
			//}
			
		//}
		//product click and related working
		public void productclick() throws InterruptedException {
			Home.click();
			JavascriptExecutor js = (JavascriptExecutor) driver;
			 js.executeScript("window.scrollBy(0, document.body.scrollHeight)");
			product.click();
			addtocart.click();
		    Thread.sleep(2000);
		   if (wishlistbtn.isEnabled()) {
			 System.out.println(" Button is clickable");
        } else {
            System.out.println(" Button is not clickable");
        }
			
		   // if (!radio.isSelected()) {
		     //   radio.click();
		    }
		  //  Select dropdown = new Select(sizeselect);
		    //dropdown.selectByVisibleText("L");
		    //Thread.sleep(2000);
		   // personalizedname.sendKeys("Greeh Ghost");
		   // Thread.sleep(2000);
		    //addtocart.click();
		    //Thread.sleep(2000);
		  //  if (wishlistbtn.isEnabled()) {
	           // System.out.println(" Button is clickable");
	        //} else {
	       //     System.out.println(" Button is not clickable");
	        //}

		   
			
		
		//cartview
		public void cartview() throws InterruptedException {
			 carticon.click();
			 Thread.sleep(2000);
			 viewcart.click();
			 Thread.sleep(2000);
			 checkout.click();
			 Thread.sleep(2000);
		}
		//payment
		public void paymentinputvalues(String fullname,String address, String city, String state,String postalcode, String phone) {
			checkoutname.sendKeys(fullname);
			checkoutaddress.sendKeys(address);
			checkoutcity.sendKeys(city);
			checkoutstate.sendKeys(state);
			checkoutpostalcode.sendKeys(postalcode);
			checkoutphone.sendKeys(phone);
		}
		public void clickcontinue() throws InterruptedException {
			 if (!checkoutradiobtn.isSelected()) {
				 checkoutradiobtn.click();
			 }
			 JavascriptExecutor js = (JavascriptExecutor) driver;
			 js.executeScript("arguments[0].scrollIntoView(true);",checkoutcontinue );
			 Thread.sleep(2000);
			 if (!checkoutcheckbox.isSelected()) {
				 checkoutcheckbox.click();
				}
		    Thread.sleep(2000);
		    checkoutcontinue.click();
		    driver.navigate().back();
		    Thread.sleep(2000);
	   	    driver.navigate().back();
		}
		//account view
		public void accountview() throws InterruptedException {
			account.click();
			myprofile.click();
			chnagepswd.click();
			Thread.sleep(2000);
			vieworder.click();
			mngwishlist.click();
			mngaddress.click();
			mngpayments.click();
			giftcardcredit.click();
			radeemgiftcard.click();
			
		}
		public void changepswdinputvalues(String cntpswd,String newpswd,String confpswd) {
			chnagepswd.click();
			currentepswd.sendKeys(cntpswd);
			this.newpswd.sendKeys(newpswd);
			newpswdconfirm.sendKeys(confpswd);
			pswdsubmit.click();
		}
		public void languageselection() throws InterruptedException {
			languagedropdown.click();
			Thread.sleep(2000);
			spain.click();
			languagedropdown.click();
			Thread.sleep(2000);
			mexico.click();
			languagedropdown.click();
			Thread.sleep(2000);
			uk.click();
			languagedropdown.click();
			Thread.sleep(2000);
			 English.click();
			}
		
		public void contactform(String name,String mail, String msg) throws InterruptedException {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			 js.executeScript("window.scrollBy(0, document.body.scrollHeight)");
			 Thread.sleep(2000);
			 contact.click();
			 Thread.sleep(2000);
			 contactname.sendKeys( name);
			 Thread.sleep(2000);
			 contactemail.sendKeys(mail);
			 Thread.sleep(2000);
			 comments.sendKeys(msg);
			 Thread.sleep(2000);
			 contactsubmit.click();
			 Thread.sleep(2000);
			 returntohome.click();
		}
		public void logout() {
			accountdropdown.click();
			logout.click();
			
		}

		public void takeLastHomeScreenshot()throws IOException {
			File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(src, new File("./screenshot/Last_Homepage.png"));
			System.out.println("Last Homepage screnshot taken");
			// TODO Auto-generated method stub
			
		}
		

	}
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	


