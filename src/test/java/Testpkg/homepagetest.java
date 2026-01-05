package Testpkg;


import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Basepkg.baseclass;
import Pagepkg.homepage;

public class homepagetest  extends baseclass{
	
		@Test(priority=0)
		public void registerAndLogin() throws InterruptedException {
			homepage page= new homepage(driver);
			page.loginlink();
			Thread.sleep(2000);
			page.inputValues("viji@gmail.com","vijitha","vijayan","suluu@122","suluu122");
			Thread.sleep(2000);
			page.submit();
			page.logininput("viji@gmail.com", "\"suluu@122");
			page.login();
		}
	   @Test(priority=1)
	 public void AllLinks() throws InterruptedException {
	   homepage page= new homepage(driver);
	   page.AllLinks();
		  // page.search();
		  // page.sort();
		  
		  }
	   @Test(priority=2)
	  public void productclick() throws InterruptedException {
	 	homepage page= new homepage(driver);	
	    	 page.productclick();
	  	 page.cartview();
	 	
	  	// page.paymentinputvalues("vijitha vijayan", "mullatharyil(h),mankulam(po)", "thalumkandam", "KL", "676312","2345436579");    	 
	  	// page.clickcontinue();
	     page.languageselection();
	    
	           
	   }
	   @Test(dependsOnMethods = {"productclick"})
	   public void contact() throws InterruptedException {
		   homepage page= new homepage(driver);	
		   page.contactform("sulochana","vsulu2468@gmail.com","This have many defects");
	   }
	   @Test(dependsOnMethods = {"contact"})
	   public void brokenlinks() throws IOException {
			List<WebElement>li=driver.findElements(By.tagName("a"));
			System.out.println("no.of links="+li.size());
			for(WebElement data:li) {
				String links=data.getAttribute("href");
				String link=data.getText();
				System.out.println(link+"---->" +links);
				linkverify(links);
			}
		}
		public void linkverify(String u) throws IOException {
			
			try {
				URL ul = new URL(u);
			
			
			HttpURLConnection con=(HttpURLConnection)ul.openConnection();
			con.setConnectTimeout(3000);
			con.connect();
			if(con.getResponseCode()==200) {
				System.out.println("valid"+u);
			}else {
				System.out.println("Invalid"+u);
			}
			
			} catch (MalformedURLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		@Test(priority=5)
		public void HomeScreenshoteTest()throws Exception{
			homepage home=new homepage(driver);
			Thread.sleep(2000);
			home.takeLastHomeScreenshot();
			}
			
		
		//@Test(dependsOnMethods = {"brokenlinks"})
		//public void commonchecking() {
			// homepage page= new homepage(driver);	
			 //page.currenturlcheck();
			 //page.textcontains();
			 //page.titlecheck();
			 //page.logodisplayed();
			
		}
		//@Test(dependsOnMethods = {"commonchecking"})
		//public void logout() {
		//homepage page= new homepage(driver);
		//page.logout();
		//}
	//}





	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	


