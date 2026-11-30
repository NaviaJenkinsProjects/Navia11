package com.stepdepfinition;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.text.DecimalFormat;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.baseclass.BaseClass;

import io.cucumber.java.en.Given;

public class Navia11 extends BaseClass {
	
	
	@Given("User {string} Search The UCC and Calculation")
	public void user_search_the_ucc_and_calculation(String string) throws InterruptedException, AWTException {
	   
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		WebDriverWait wait7 = new WebDriverWait(driver, java.time.Duration.ofSeconds(7));
        WebElement element = wait7.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='funds_show clientListDropDown']")));
		
		Actions f=new Actions(driver);
		f.moveToElement(element).perform();
		f.click(element).perform();
		Thread.sleep(1000);
		
		WebElement element2 = driver.findElement(By.xpath("//span[@class='select2-selection__rendered']"));
		element2.click();
		Thread.sleep(1000);
		
		WebElement element21 = driver.findElement(By.xpath("//input[@class='select2-search__field']"));
		element21.click();
		Thread.sleep(1000);
		element21.sendKeys(string);
		
		Thread.sleep(1000);
		
		Robot robot=new Robot();
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		
		Thread.sleep(1000);
		
	}
	
	@Given("user navigates to Positions page")
	public void user_navigates_to_positions_page() throws InterruptedException {
	    
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		
		try {
			
			//WebDriverWait wait7 = new WebDriverWait(driver, java.time.Duration.ofSeconds(7));
	        WebElement element = driver.findElement(By.xpath("//span[contains(text(),'Position')]//parent::a"));
			
			Actions f=new Actions(driver);
			f.moveToElement(element).perform();
			f.click(element).perform();
			Thread.sleep(1000);
			
			try {
				
				
				driver.findElement(By.xpath("//span[contains(text(),'Position')]//parent::as")).click();
				
			} catch (Exception e) {
				// TODO: handle exception
			}
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		
		
		
		
	}

	@Given("Current Value should be calculated correctly")
	public void current_value_should_be_calculated_correctly() throws InterruptedException {

		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		
		List<WebElement> elements = driver.findElements(By.xpath("//div[@class='dhx_grid-row ']//descendant::span[@class='order_fil']"));
		
		for (WebElement webElement : elements) {
			
			String name = webElement.getText();
			
			
			//if (name.contains("NIFTY")) {
				
				
				
				
			//} else {

				
			try {
				Actions f=new Actions(driver);
				WebElement element = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[contains(@class,'dhx_grid-row')]//descendant::span[contains(@class,'cntx_menu netposition_context ')]"));
				element.click();
				Thread.sleep(500);
				
				WebDriverWait wait7 = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
		        WebElement element1 = wait7.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Info')]")));
				
				
				f.moveToElement(element1).perform();
				f.click(element1).perform();
				Thread.sleep(1000);

			} catch (Exception e) {
				
				try {
					
					Actions f=new Actions(driver);
					WebElement element = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[contains(@class,'dhx_grid-row')]//descendant::span[contains(@class,'cntx_menu netposition_context ')]"));
					JavascriptExecutor js = (JavascriptExecutor) driver;

				       js.executeScript("arguments[0].scrollIntoView(true);", element);
					Thread.sleep(1000);
					element.click();
					
					
					WebDriverWait wait7 = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
			        WebElement element1 = wait7.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Info')]")));
					
					
					f.moveToElement(element1).perform();
					
					js.executeScript("arguments[0].click();", element1);
					Thread.sleep(1000);
					
					
				} catch (Exception e2) {
					
					//Thread.sleep(1000);)
					
					JavascriptExecutor js = (JavascriptExecutor) driver;
				       js.executeScript("window.scrollBy(0,100);");
				       //js.executeScript("window.scrollBy(0,200);");
					
					Actions f=new Actions(driver);
					WebElement element = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[contains(@class,'dhx_grid-row')]//descendant::span[contains(@class,'cntx_menu netposition_context ')]"));
					
					f.moveToElement(element).perform();
					Thread.sleep(1000);
					f.click(element).perform();
					
					
					WebDriverWait wait7 = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
			        WebElement element1 = wait7.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Info')]")));
					
					
					f.moveToElement(element1).perform();
					
					js.executeScript("arguments[0].click();", element1);
					Thread.sleep(1000);
					
				}
				
				
				
			}
				
				
				WebElement element2 = driver.findElement(By.xpath("//li[contains(text(),'Net qty')]//child::span"));
				String text1 = element2.getText();
				String s = text1.replaceAll("[^0-9.-]", "");
				double netQty = Double.parseDouble(s);
				
				WebElement element21 = driver.findElement(By.xpath("(//li[contains(text(),'Qty')]//child::span)[1]"));
				String text2 = element21.getText();
				String s1 = text2.replaceAll("[^0-9.-]", "");
				double bfQty = Double.parseDouble(s1);
				
				WebElement elem = driver.findElement(By.xpath("(//li[contains(text(),'Qty')]//child::span)[2]"));
				String text3 = elem.getText();
				String s2 = text3.replaceAll("[^0-9.-]", "");
				double buyQty = Double.parseDouble(s2);
				
				WebElement elem1 = driver.findElement(By.xpath("(//li[contains(text(),'Qty')]//child::span)[3]"));
				String text4 = elem1.getText();
				String s3 = text4.replaceAll("[^0-9.-]", "");
				double sellQty = Double.parseDouble(s3);
				
				WebElement elem11 = driver.findElement(By.xpath("(//li[contains(text(),'Avg price')]//child::span)[1]"));
				String text41 = elem11.getText();
				String s31 = text41.replaceAll("[^0-9.-]", "");
				double buyAvePrice = Double.parseDouble(s31);
				
				WebElement elem111 = driver.findElement(By.xpath("(//li[contains(text(),'Avg price')]//child::span)[2]"));
				String text411 = elem111.getText();
				String s311 = text411.replaceAll("[^0-9.-]", "");
				double sellAvePrice = Double.parseDouble(s311);
				
				WebElement elem2 = driver.findElement(By.xpath("//li[text()='Price']//child::span"));
				String tex = elem2.getText();
				String ss = tex.replaceAll("[^0-9.-]", "");
				double bfAvePrice = Double.parseDouble(ss);
				
				
				if (netQty==0) {
					
					
					if (bfQty==0 && buyQty==sellQty) {
						
						String p = "\u001B[33m";
						System.out.println(p+"User has squared off "+name+" trading positions across all segments for today.");
						
						Thread.sleep(1000);
						WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
						JavascriptExecutor js = (JavascriptExecutor) driver;
					    js.executeScript("arguments[0].click();", element3);
						
					}
					
					else if (bfQty>0 && sellQty==bfQty ) {  
						
						String p = "\u001B[33m";
						System.out.println(p+"User has squared off "+name+" trading positions across all segments for today.");
						
						Thread.sleep(1000);
						WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
						JavascriptExecutor js = (JavascriptExecutor) driver;
					    js.executeScript("arguments[0].click();", element3);
						
					}
					
                   else if (bfQty<0 && buyQty==bfQty ) {
						
						String p = "\u001B[33m";
						System.out.println(p+"User has squared off "+name+" trading positions across all segments for today.");
						
						Thread.sleep(1000);
						WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
						JavascriptExecutor js = (JavascriptExecutor) driver;
					    js.executeScript("arguments[0].click();", element3);
						
					}
					
					
                   else if (bfQty!=0 && buyQty!=0 || sellQty!=0  ) {
						
						String p = "\u001B[33m";
						System.out.println(p+"User has squared off "+name+" trading positions across all segments for today.");
						
						Thread.sleep(1000);
						WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
						JavascriptExecutor js = (JavascriptExecutor) driver;
					    js.executeScript("arguments[0].click();", element3);
						
					}
					
					
					
				}
				
				//--------------------------------------------------------------------------------------------------------
				
				else if(netQty>0) {    //+ (Positive)
					
					if (bfQty==0 && sellQty==0 && buyQty==netQty) {  //(Only Buy)
						
						String d = "\u001B[0m";
						double sum =buyAvePrice/buyQty;
						String rt = String.valueOf(sum);
						double value = Double.parseDouble(rt);
						System.out.println(d+"Buy Net Average Value : "+value);
						
						Thread.sleep(1000);
						WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
						JavascriptExecutor js = (JavascriptExecutor) driver;
					    js.executeScript("arguments[0].click();", element3);
						
					    WebElement elemnt11 = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[@class='dhx_grid-row ']//descendant::span[contains(@class,'new_net_avg')]"));
						String ghd = elemnt11.getText();
						String textr = ghd.replaceAll("[^0-9.-]", "");
						double hg = Double.parseDouble(textr);
						double netAvarage = Math.round(hg * 100.0) / 100.0;
						System.out.println(d+name+" Stock to Net Average Value : "+netAvarage);
						
						
						if (netAvarage==value) {
							
							String p = "\u001B[35m";
							System.out.println(p+"Navia Net Average value is calculated and displayed correctly as expected.");
							
						}
						
						else {
							
							String red = "\u001B[31m";
							System.out.println(red+"Navia Net Average Value MisMatch : "+value);
							
						}
						
					}
					
					else if(netQty==bfQty && sellQty==0 && buyQty==0 ) {   //(Only Brought Forward Holding)
						
						Thread.sleep(1000);
						
						String d = "\u001B[0m";
						System.out.println(d+"Brought Forward to Net Average Value : "+bfAvePrice);
						
						WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
						JavascriptExecutor js = (JavascriptExecutor) driver;
					    js.executeScript("arguments[0].click();", element3);
						
					    WebElement elemnt11 = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[@class='dhx_grid-row ']//descendant::span[contains(@class,'new_net_avg')]"));
						String fg = elemnt11.getText();
						String qq = fg.replaceAll("[^0-9.-]", "");
						//double hg = Double.parseDouble(textr);
						
						double hg = Double.parseDouble(qq);
						double netAvarage = Math.round(hg * 100.0) / 100.0;
						System.out.println(d+name+" Stock to Net Average Value : "+netAvarage);
						
						
						if (netAvarage==bfAvePrice) {
							
							String p = "\u001B[35m";
							System.out.println(p+"Navia Net Average value is calculated and displayed correctly as expected.");
							
						}
						
						else {
							
							String red = "\u001B[31m";
							System.out.println(red+"Navia Net Average Value MisMatch : "+bfAvePrice);
							
						}
						
					}
					
					
					else if (netQty!=0 && bfQty!=0 && buyQty!=0 && sellQty==0 ) {   //buy-->BF--->Again buy
						
	                    Thread.sleep(1000);
							
							String d = "\u001B[0m";
							
							double bfValue = bfQty * bfAvePrice;
							double newBuyValue = buyQty * buyAvePrice;
							double totalQty = bfQty + buyQty;
							double totalValue = bfValue + newBuyValue;
							double netAverage = totalValue / totalQty;
							
							System.out.println(d+"Brought Forward to Net Average Value : "+netAverage);
							
							WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
							JavascriptExecutor js = (JavascriptExecutor) driver;
						    js.executeScript("arguments[0].click();", element3);
							
						    WebElement elemnt11 = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[@class='dhx_grid-row ']//descendant::span[contains(@class,'new_net_avg')]"));
							String fg = elemnt11.getText();
							String ff = fg.replaceAll("[^0-9.-]", "");
							double hg = Double.parseDouble(ff);
							double netAvarage = Math.round(hg * 100.0) / 100.0;
							System.out.println(d+name+" Stock to Net Average Value : "+netAvarage);
							
							if (netAvarage==bfAvePrice) {
								
								String p = "\u001B[35m";
								System.out.println(p+"Navia Net Average value is calculated and displayed correctly as expected.");
								
							}
							
							else {
								
								String red = "\u001B[31m";
								System.out.println(red+"Navia Net Average Value MisMatch : "+bfAvePrice);
								
							}
							
						}
					
					
					
					
					
					

					//------------------------------------------------------------------------------------------------
					
				}
				
                else if(netQty<0) {  //- (Negative)
					
					if (bfQty==0 && buyQty==00 && sellQty!=0 ) {   //only sell
						Thread.sleep(1000);
						String d = "\u001B[0m";
						double sum = sellAvePrice / sellQty;

						System.out.println(sum);

						Thread.sleep(1000);

						String kk = String.format("%.2f", sum);

						String vv = kk.replaceAll("[^0-9.-]", "");

						double value = Double.parseDouble(vv);

						System.out.println(d + " Sell Net Average Value : " + value);
						
						Thread.sleep(1000);
						WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
						JavascriptExecutor js = (JavascriptExecutor) driver;
					    js.executeScript("arguments[0].click();", element3);
						
					    WebElement elemnt11 = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[@class='dhx_grid-row ']//descendant::span[contains(@class,'new_net_avg')]"));
						String ghd = elemnt11.getText();
						String ff = ghd.replaceAll("[^0-9.-]", "");
						double hg = Double.parseDouble(ff);
						double netAvarage = Math.round(hg * 100.0) / 100.0;
						System.out.println(d+name+" Stock to Net Average Value : "+netAvarage);
						
						
						if (netAvarage==value) {
							
							String p = "\u001B[35m";
							System.out.println(p+"Navia Net Average value is calculated and displayed correctly as expected.");
							
						}
						
						else {
							
							String red = "\u001B[31m";
							System.out.println(red+"Navia Net Average Value MisMatch : "+value);
							
						}
						
						
						
					}
					
				else if (netQty==bfQty && buyQty==0 && sellQty==0 ) {   //Only BF sell
						
                       Thread.sleep(1000);
						
						String d = "\u001B[0m";
						System.out.println(d+"Brought Forward to Net Average Value : "+bfAvePrice);
						
						WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
						JavascriptExecutor js = (JavascriptExecutor) driver;
					    js.executeScript("arguments[0].click();", element3);
						
					    WebElement elemnt11 = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[@class='dhx_grid-row ']//descendant::span[contains(@class,'new_net_avg')]"));
						String fg = elemnt11.getText();
						String ff = fg.replaceAll("[^0-9.-]", "");
						double sd = Double.parseDouble(ff);
						double netAvarage = Math.round(sd * 100.0) / 100.0;
						System.out.println(d+name+" Stock to Net Average Value : "+netAvarage);
						
						
						if (netAvarage==bfAvePrice) {
							
							String p = "\u001B[35m";
							System.out.println(p+"Navia Net Average value is calculated and displayed correctly as expected.");
							
						}
						
						else {
							
							String red = "\u001B[31m";
							System.out.println(red+"Navia Net Average Value MisMatch : "+bfAvePrice);
							
						}
						
					}
					
					
				else if (netQty!=0 && bfQty!=0 && buyQty==0 && sellQty!=0 ) {   //Sell-->BF--->Again Sell
					
                    Thread.sleep(1000);
						
						String d = "\u001B[0m";
						
						double bfSellValue = bfQty * bfAvePrice;
						double newSellValue = sellQty * sellAvePrice;

						double totalQty = bfQty + sellQty;
						double totalValue = bfSellValue + newSellValue;

						double value = 0;

						if (totalQty != 0) {
						    value = totalValue / totalQty;
						}

						double netAvgSell = Math.round(value * 100.0) / 100.0;

						System.out.println("Brought Forward to Net Average Value : " + netAvgSell);
						
//						double value = totalValue / totalQty;
//						System.out.println(value);
//						String str = String.valueOf(value);
//						//String c = String.valueOf(str);
//						System.out.println("---"+str);
//						Thread.sleep(1000);
//						//String w = str.replaceAll("[^0-9.-]", "");
//						String jk = String.format("%.2f", str);
//						
//						double netAvgSell = Double.parseDouble(jk);
//						System.out.println(d+"Brought Forward to Net Average Value : "+netAvgSell);
						
						WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
						JavascriptExecutor js = (JavascriptExecutor) driver;
					    js.executeScript("arguments[0].click();", element3);
						
					    WebElement elemnt11 = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[@class='dhx_grid-row ']//descendant::span[contains(@class,'new_net_avg')]"));
						String fg = elemnt11.getText();
						String ff = fg.replaceAll("[^0-9.-]", "");
						double sd = Double.parseDouble(ff);
						double netAvarage = Math.round(sd * 100.0) / 100.0;
						System.out.println(d+name+" Stock to Net Average Value : "+netAvarage);
						
						if (netAvarage==bfAvePrice) {
							
							String p = "\u001B[35m";
							System.out.println(p+"Navia Net Average value is calculated and displayed correctly as expected.");
							
						}
						
						else {
							
							String red = "\u001B[31m";
							System.out.println(red+"Navia Net Average Value MisMatch : "+bfAvePrice);
							
						}
						
					}
					
					
					
               else if (netQty!=0 && bfQty!=0 && buyQty!=0 && sellQty==0 ) {   //Sell-->BF--->buy
					
                    Thread.sleep(1000);
						
						String d = "\u001B[0m";
						
						double netQty1 = bfQty - buyQty;

						// Realized P/L for covered quantity
						//double realizedPL = (bfAvePrice - buyAvePrice) * buyQty;

						// Net Average Price
						double netAvg;
						if (netQty1 > 0) {
						  
						    netAvg = bfAvePrice;
						    System.out.println(d+"Brought Forward in "+name+" to Net Average Value : "+netAvg);
						    
						} else if (netQty1 == 0) {
						    netAvg = 0.0;
						    System.out.println(d+"Brought Forward  in "+name+" to Net Average Value : "+netAvg);
						    
						} else {
						    netAvg = buyAvePrice;
						    System.out.println(d+"Brought Forward in "+name+" to Net Average Value : "+netAvg);
						}

						
						
						WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
						JavascriptExecutor js = (JavascriptExecutor) driver;
					    js.executeScript("arguments[0].click();", element3);
						
					    WebElement elemnt11 = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[@class='dhx_grid-row ']//descendant::span[contains(@class,'new_net_avg')]"));
						String fg = elemnt11.getText();
						String ff = fg.replaceAll("[^0-9.-]", "");
						double valuefg = Double.parseDouble(ff);
						double netAvarage = Math.round(valuefg * 100.0) / 100.0;
						System.out.println(d+name+" Stock to Net Average Value : "+netAvarage);
						
						if (netAvarage==bfAvePrice) {
							
							String p = "\u001B[35m";
							System.out.println(p+"Navia Net Average value is calculated and displayed correctly as expected.");
							
						}
						
						else {
							
							String red = "\u001B[31m";
							System.out.println(red+"Navia Net Average Value MisMatch : "+bfAvePrice);
							
						}
						
					}
				
					
					
					
					
					
				}
				
				
				
				
				
				else {
					
					
					System.out.println("Invalid your Stock Name is : "+name);
					WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
					JavascriptExecutor js = (JavascriptExecutor) driver;
				    js.executeScript("arguments[0].click();", element3);
					
				}
				
				
				
				
				
				
			//}
			
			
			
			
			
			
//			WebElement element11 = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[@class='dhx_grid-row ']//descendant::div[contains(@data-dhx-col-id,'NetQty')]"));
//			String netQty1 = element11.getText();
//			
//			WebElement elemnt11 = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[@class='dhx_grid-row ']//descendant::span[contains(@class,'new_net_avg')]"));
//			String netAvarage = elemnt11.getText();
//			
//			WebElement element111 = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[@class='dhx_grid-row ']//descendant::span[contains(@class,'ltp')]"));
//			String ltp = element111.getText();
//			
//			WebElement elemen = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[@class='dhx_grid-row ']//descendant::div[contains(@data-dhx-col-id,'CPPL')]//child::div"));
//			String pl = elemen.getText();
//			
			
			
			
			
			
		}
		
	}

	@Given("User Check The P&L Value should be calculated correctly")
	public void user_check_the_p_l_value_should_be_calculated_correctly() throws InterruptedException {
	   
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		
		List<WebElement> elements = driver.findElements(By.xpath("//div[contains(@class,'dhx_grid-row')]//descendant::span[@class='order_fil']"));
		
		for (WebElement webElement : elements) {
			
			String name = webElement.getText();
				
			try {
				Actions f=new Actions(driver);
				WebElement element = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[contains(@class,'dhx_grid-row')]//descendant::span[contains(@class,'cntx_menu netposition_context ')]"));
				element.click();
				Thread.sleep(500);
				
				WebDriverWait wait7 = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
		        WebElement element1 = wait7.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Info')]")));
				
				
				f.moveToElement(element1).perform();
				f.click(element1).perform();
				Thread.sleep(1000);

			} catch (Exception e) {
				
				try {
					
					Actions f=new Actions(driver);
					WebElement element = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[contains(@class,'dhx_grid-row')]//descendant::span[contains(@class,'cntx_menu netposition_context ')]"));
					JavascriptExecutor js = (JavascriptExecutor) driver;

				       js.executeScript("arguments[0].scrollIntoView(true);", element);
					Thread.sleep(1000);
					element.click();
					
					
					WebDriverWait wait7 = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
			        WebElement element1 = wait7.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Info')]")));
					
					
					f.moveToElement(element1).perform();
					
					js.executeScript("arguments[0].click();", element1);
					Thread.sleep(1000);
					
					
				} catch (Exception e2) {
					
					JavascriptExecutor js = (JavascriptExecutor) driver;
				       js.executeScript("window.scrollBy(0,100);");
				       //js.executeScript("window.scrollBy(0,200);");
					
					Actions f=new Actions(driver);
					WebElement element = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[contains(@class,'dhx_grid-row')]//descendant::span[contains(@class,'cntx_menu netposition_context ')]"));
					
					f.moveToElement(element).perform();
					Thread.sleep(1000);
					f.click(element).perform();
					
					
					WebDriverWait wait7 = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
			        WebElement element1 = wait7.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Info')]")));
					
					
					f.moveToElement(element1).perform();
					
					js.executeScript("arguments[0].click();", element1);
					Thread.sleep(1000);
					
				}
				
				
				
			}
				
				
				WebElement element2 = driver.findElement(By.xpath("//li[contains(text(),'Net qty')]//child::span"));
				String text1 = element2.getText();
				String s = text1.replaceAll("[^0-9.-]", "");
				double netQty = Double.parseDouble(s);
				
				WebElement element21 = driver.findElement(By.xpath("(//li[contains(text(),'Qty')]//child::span)[1]"));
				String text2 = element21.getText();
				String s1 = text2.replaceAll("[^0-9.-]", "");
				double bfQty = Double.parseDouble(s1);
				
				WebElement elem = driver.findElement(By.xpath("(//li[contains(text(),'Qty')]//child::span)[2]"));
				String text3 = elem.getText();
				String s2 = text3.replaceAll("[^0-9.-]", "");
				double buyQty = Double.parseDouble(s2);
				
				WebElement elem1 = driver.findElement(By.xpath("(//li[contains(text(),'Qty')]//child::span)[3]"));
				String text4 = elem1.getText();
				String s3 = text4.replaceAll("[^0-9.-]", "");
				double sellQty = Double.parseDouble(s3);
				
				WebElement elem11 = driver.findElement(By.xpath("(//li[contains(text(),'Avg price')]//child::span)[1]"));
				String text41 = elem11.getText();
				String s31 = text41.replaceAll("[^0-9.-]", "");
				double buyAvePrice = Double.parseDouble(s31);
				
				WebElement elem111 = driver.findElement(By.xpath("(//li[contains(text(),'Avg price')]//child::span)[2]"));
				String text411 = elem111.getText();
				String s311 = text411.replaceAll("[^0-9.-]", "");
				double sellAvePrice = Double.parseDouble(s311);
				
				WebElement elem2 = driver.findElement(By.xpath("//li[text()='Price']//child::span"));
				String tex = elem2.getText();
				String ss = tex.replaceAll("[^0-9.-]", "");
				double bfAvePrice = Double.parseDouble(ss);
		
                if (netQty==0) {
					
					
					if (bfQty==0 && buyQty==sellQty) {
						
						String p = "\u001B[33m";
						System.out.println(p+"User has squared off "+name+" trading positions across all segments for today.");
						
						Thread.sleep(1000);
						WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
						JavascriptExecutor js = (JavascriptExecutor) driver;
					    js.executeScript("arguments[0].click();", element3);
						
					}
					
					else if (bfQty>0 && sellQty==bfQty ) {  
						
						String p = "\u001B[33m";
						System.out.println(p+"User has squared off "+name+" trading positions across all segments for today.");
						
						Thread.sleep(1000);
						WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
						JavascriptExecutor js = (JavascriptExecutor) driver;
					    js.executeScript("arguments[0].click();", element3);
						
					}
					
                   else if (bfQty<0 && buyQty==bfQty ) {
						
						String p = "\u001B[33m";
						System.out.println(p+"User has squared off "+name+" trading positions across all segments for today.");
						
						Thread.sleep(1000);
						WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
						JavascriptExecutor js = (JavascriptExecutor) driver;
					    js.executeScript("arguments[0].click();", element3);
						
					}
					
					
                   else if (bfQty!=0 && buyQty!=0 || sellQty!=0  ) {
						
						String p = "\u001B[33m";
						System.out.println(p+"User has squared off "+name+" trading positions across all segments for today.");
						
						Thread.sleep(1000);
						WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
						JavascriptExecutor js = (JavascriptExecutor) driver;
					    js.executeScript("arguments[0].click();", element3);
						
					}
					
					Thread.sleep(1000);
					
				}

//================================================================================
				
                else if(netQty>0) {    //+ (Positive)  Long
                	
                	
                	String d = "\u001B[0m";
					
                	double yy = netQty-buyQty;
					String hj = String.format("%.2f", yy);
					String stringValue = hj.replaceAll("[^0-9.]", "");
					double openposition = Double.parseDouble(stringValue);
					double yy1 = netQty-openposition;
					String hj1 = String.format("%.2f", yy1);
					String stringValue1 = hj1.replaceAll("[^0-9.]", "");
					double closeposition = Double.parseDouble(stringValue1);
					
					WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
					JavascriptExecutor js = (JavascriptExecutor) driver;
				    js.executeScript("arguments[0].click();", element3);
				    
				    Actions f=new Actions(driver);
					WebElement element = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[contains(@class,'dhx_grid-row')]//descendant::span[contains(@class,'cntx_menu netposition_context ')]"));
					element.click();
					Thread.sleep(500);
					
					WebDriverWait wait7 = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
			        WebElement element1 = wait7.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Buy']")));
					
					
					f.moveToElement(element1).perform();
					f.click(element1).perform();
					Thread.sleep(1000);
				    
					WebElement element4 = driver.findElement(By.xpath("//div[@class='lot']"));
					String gh = element4.getText();
					String[] parts = gh.split("=");
			        String value = parts[1].replaceAll("[^0-9.-]", "").trim();
					double lot = Double.parseDouble(value);
					System.out.println(d+name+" Stock to Lot Size : "+lot);
					
					WebElement element5 = driver.findElement(By.xpath("//button[@data-dhx-id='close']"));
					element5.click();
					
					WebElement element111 = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[@class='dhx_grid-row ']//descendant::span[contains(@class,'ltp')]"));
       				String ltps = element111.getText();
       				String bn = ltps.split(" ")[0];
       				double ltp = Double.parseDouble(bn);
					System.out.println(d+name+" Stock to LTP Value : "+ltp);
					
					double x1 = bfQty*bfAvePrice;
					double x2 = x1*lot;
					double x3 = buyQty*buyAvePrice;
					double x4 = x3*lot;
					double x5 = bfQty+buyQty;
					double x6 = x5*lot;
					double x7 = x2+x4;
					double daybuy = x7/x6;
					
					double y1 = bfQty*bfAvePrice;
					double y2 = y1*lot;
					double y3 = sellQty*sellAvePrice;
					double y4 = y3*lot;
					double y5 = bfQty+sellQty;
					double y6 = y5*lot;
					double y7 = y2+y4;
					double daysell = y7/y6;
					
					
					double a1 = daysell-daybuy;
					double a2 = a1*lot;
					double a = a2*closeposition;
					
					double b1 = ltp-daybuy;
					double b2 = b1*openposition;
					double b = b2*lot;
					
					double c = a+b;
					
					System.out.println(c);
					//String c = String.valueOf(gg);
					String hj11 = String.format("%.2f", c);
					String stringValue11 = hj11.replaceAll("[^0-9.-]", "");
				
					double pl = Double.parseDouble(stringValue11);
					
					String n = "\u001B[34m";
					System.out.println(n+"Profit and Loss value is : "+pl);
					
					
					WebElement elemen = driver.findElement(By.xpath("(//span[contains(text(),'"+name+"')]//ancestor::div[@class='dhx_grid-row ']//descendant::div[contains(@data-dhx-col-id,'PL')]//child::div)[1]"));
             		String pl1 = elemen.getText();
					String ff = pl1.replaceAll("[^0-9.-]", "");
					double hg = Double.parseDouble(ff);
					System.out.println(n+name+" Stock to P&L Value : "+hg);
					
					if (pl==hg) {
						
						String p = "\u001B[35m";
						System.out.println(p+"Navia P/L value is calculated and displayed correctly as expected.");
						
					}
					
					else {
						
						String red = "\u001B[31m";
						System.out.println(red+"Navia P/L Value MisMatch : "+pl);
						
					}
            	   
                	
                	
                	
            	   
            	   
	
                  }
                
//================================================================================
				
                else if(netQty<0) {    //- (Negative)  Short
                	
                	
                	String d = "\u001B[0m";
					
					double yy = netQty-buyQty;
					String hj = String.format("%.2f", yy);
					String stringValue = hj.replaceAll("[^0-9.]", "");
					double openposition = Double.parseDouble(stringValue);
					double yy1 = netQty-openposition;
					String hj1 = String.format("%.2f", yy1);
					String stringValue1 = hj1.replaceAll("[^0-9.]", "");
					double closeposition = Double.parseDouble(stringValue1);
					
					WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
					JavascriptExecutor js = (JavascriptExecutor) driver;
				    js.executeScript("arguments[0].click();", element3);
				    
				    Actions f=new Actions(driver);
					WebElement element = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[contains(@class,'dhx_grid-row')]//descendant::span[contains(@class,'cntx_menu netposition_context ')]"));
					element.click();
					Thread.sleep(500);
					
					WebDriverWait wait7 = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
			        WebElement element1 = wait7.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Buy']")));
					
					
					f.moveToElement(element1).perform();
					f.click(element1).perform();
					Thread.sleep(1000);
				    
					WebElement element4 = driver.findElement(By.xpath("//div[@class='lot']"));
					String gh = element4.getText();
					String[] parts = gh.split("=");
			        String value = parts[1].replaceAll("[^0-9.-]", "").trim();
					double lot = Double.parseDouble(value);
					System.out.println(d+name+" Stock to Lot Size : "+lot);
					
					WebElement element5 = driver.findElement(By.xpath("//button[@data-dhx-id='close']"));
					element5.click();
					
					WebElement element111 = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[@class='dhx_grid-row ']//descendant::span[contains(@class,'ltp')]"));
       				String ltps = element111.getText();
       				String bn = ltps.split(" ")[0];
       				double ltp = Double.parseDouble(bn);
					System.out.println(d+name+" Stock to LTP Value : "+ltp);
					
					double x1 = bfQty*bfAvePrice;
					double x2 = x1*lot;
					double x3 = buyQty*buyAvePrice;
					double x4 = x3*lot;
					double x5 = bfQty+buyQty;
					double x6 = x5*lot;
					double x7 = x2+x4;
					double daybuy = x7/x6;
					
					double y1 = bfQty*bfAvePrice;
					double y2 = y1*lot;
					double y3 = sellQty*sellAvePrice;
					double y4 = y3*lot;
					double y5 = bfQty+sellQty;
					double y6 = y5*lot;
					double y7 = y2+y4;
					double daysell = y7/y6;
					
					double a1 = daysell-daybuy;
					double a2 = a1*lot;
					double a = a2*closeposition;
					
					double b1 = daysell-ltp;
					double b2 = b1*openposition;
					double b = b2*lot;
					
					double c = a+b;
				
					String kk = String.format("%.2f", c);
					String jk = kk.replaceAll("[^0-9.-]", "");
					double pl = Double.parseDouble(jk);
					
					String n = "\u001B[34m";
					System.out.println(n+"Profit and Loss value is : "+pl);
					
					
					WebElement elemen = driver.findElement(By.xpath("(//span[contains(text(),'"+name+"')]//ancestor::div[@class='dhx_grid-row ']//descendant::div[contains(@data-dhx-col-id,'DayPL')]//child::div)[1]"));
             		String pl1 = elemen.getText();
					String ff = pl1.replaceAll("[^0-9.-]", "");
					double hg = Double.parseDouble(ff);
					System.out.println(n+name+" Stock to P&L Value : "+hg);
					
					if (pl==hg) {
						
						String p = "\u001B[35m";
						System.out.println(p+"Navia P/L value is calculated and displayed correctly as expected.");
						
					}
					
					else {
						
						String red = "\u001B[31m";
						System.out.println(red+"Navia P/L Value MisMatch : "+pl);
						
					}
            	   
                	
                  }
				
				
				
				else {


					System.out.println("Invalid your Stock Name is : "+name);
					WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
					JavascriptExecutor js = (JavascriptExecutor) driver;
				    js.executeScript("arguments[0].click();", element3);
				    
				}
				
				
				
		
				
		}
		
	}

	
	@Given("User Navigate The Funds Page")
	public void user_navigate_the_funds_page() throws InterruptedException {
	  
		Thread.sleep(3000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		WebDriverWait wait1 = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
		WebElement element2 = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@onclick,'FundsAndMargin()')]")));
		element2.click();
		
		Thread.sleep(1000);
		
	}

	@Given("User Check Used Margin Value should be calculated correctly")
	public void user_check_used_margin_value_should_be_calculated_correctly() throws InterruptedException {
	    
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		String a = "\u001B[0m";
		String b = "\u001B[34m";
		
		DecimalFormat df = new DecimalFormat("0.00");

		// ================= Used Margin =================
		Thread.sleep(3000);
		WebElement element2 = driver.findElement(
		    By.xpath("(//div[contains(@class,'total_margin')]//following-sibling::h2)[2]")
		);
		String text1 = element2.getText();
		String s = text1.replace("₹", "").replace(",", "").replace(" ", "").trim();
		double usedmargin = Double.parseDouble(s);
		System.out.println(b + "Navia Margin Value : " + df.format(usedmargin));

		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[contains(text(),'Margin Splitup')])[1]")).click();

		// ================= Credit for Sale =================
		WebElement element21 = driver.findElement(By.xpath("//span[contains(@id,'credit-for-sale')]"));
		String text2 = element21.getText();
		String s1 = text2.replace("₹", "").replace(",", "").replace(" ", "").trim();
		double f = Double.parseDouble(s1);
		System.out.println(a + "Credit for sale : " + df.format(f));

		// ================= Span =================
		WebElement elem = driver.findElement(By.xpath("(//span[contains(@id,'span')])[1]"));
		String text3 = elem.getText();
		String s2 = text3.replace("₹", "").replace(",", "").replace(" ", "").trim();
		double l = Double.parseDouble(s2);
		System.out.println(a + "Span : " + df.format(l));

		// ================= Exposure =================
		WebElement elem1 = driver.findElement(By.xpath("(//span[contains(@id,'span')])[2]"));
		String text4 = elem1.getText();
		String s3 = text4.replace("₹", "").replace(",", "").replace(" ", "").trim();
		double m = Double.parseDouble(s3);
		System.out.println(a + "Exposure : " + df.format(m));

		// ================= Net Premium =================
		WebElement elem11 = driver.findElement(By.xpath("(//span[contains(@id,'span')])[3]"));
		String text41 = elem11.getText();
		String s31 = text41.replace("₹", "").replace(",", "").replace(" ", "").trim();
		double n = Double.parseDouble(s31);
		System.out.println(a + "Net Premium : " + df.format(n));

		// ================= Charges =================
		WebElement elem111 = driver.findElement(By.xpath("(//span[contains(@id,'span')])[4]"));
		String text411 = elem111.getText();
		String s311 = text411.replace("₹", "").replace(",", "").replace(" ", "").trim();
		double o = Double.parseDouble(s311);
		System.out.println(a + "Charges : " + df.format(o));

		// ================= Delivery Margin =================
		WebElement vvvv = driver.findElement(By.xpath("(//span[contains(@id,'delivery-margin')])[1]"));
		String text4111 = vvvv.getText();
		String s3111 = text4111.replace("₹", "").replace(",", "").replace(" ", "").trim();
		double q = Double.parseDouble(s3111);
		System.out.println(a + "Delivery Margin : " + df.format(q));

		// ================= P&L Margin =================
		WebElement gg = driver.findElement(By.xpath("(//span[contains(@id,'pl-margin')])[1]"));
		String hh = gg.getText();
		String ss = hh.replace("₹", "").replace(",", "").replace(" ", "").trim();
		double t = Double.parseDouble(ss);
		System.out.println(a + "P&L Margin : " + df.format(t));
		
		
//		WebElement gg1 = driver.findElement(By.xpath("(//li[contains(text(),'Avg price')]//child::span)[2]"));
//		String hh1 = gg1.getText();
//		String ss1 = hh1.replaceAll("[^0-9.-]", "");
//		double tt1 = Double.parseDouble(ss1);
//		
//		WebElement gg11 = driver.findElement(By.xpath("(//li[contains(text(),'Avg price')]//child::span)[2]"));
//		String hh11 = gg11.getText();
//		String ss11 = hh11.replaceAll("[^0-9.-]", "");
//		double tt11 = Double.parseDouble(ss11);
//		
		
		
		
		double c=l+m+n+o+q+t-f;
	
		System.out.println(b + "Total Value : " + df.format(c));
		
		if (usedmargin==c) {
			
			System.out.println("Equal");
		}
		
		
		Thread.sleep(1000);
		
	}
	
	
	@Given("User Check The Todays P&L Value should be calculated correctly")
	public void user_check_the_todays_p_l_value_should_be_calculated_correctly() throws InterruptedException {Thread.sleep(2000);
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
	
	List<WebElement> elements = driver.findElements(By.xpath("//div[contains(@class,'dhx_grid-row')]//descendant::span[@class='order_fil']"));
	
	for (WebElement webElement : elements) {
		
		String name = webElement.getText();
			
		try {
			Actions f=new Actions(driver);
			WebElement element = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[contains(@class,'dhx_grid-row')]//descendant::span[contains(@class,'cntx_menu netposition_context ')]"));
			element.click();
			Thread.sleep(500);
			
			WebDriverWait wait7 = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
	        WebElement element1 = wait7.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Info')]")));
			
			
			f.moveToElement(element1).perform();
			f.click(element1).perform();
			Thread.sleep(1000);

		} catch (Exception e) {
			
			try {
				
				Actions f=new Actions(driver);
				WebElement element = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[contains(@class,'dhx_grid-row')]//descendant::span[contains(@class,'cntx_menu netposition_context ')]"));
				JavascriptExecutor js = (JavascriptExecutor) driver;

			       js.executeScript("arguments[0].scrollIntoView(true);", element);
				Thread.sleep(1000);
				element.click();
				
				
				WebDriverWait wait7 = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
		        WebElement element1 = wait7.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Info')]")));
				
				
				f.moveToElement(element1).perform();
				
				js.executeScript("arguments[0].click();", element1);
				Thread.sleep(1000);
				
				
			} catch (Exception e2) {
				
				JavascriptExecutor js = (JavascriptExecutor) driver;
			       js.executeScript("window.scrollBy(0,100);");
			       //js.executeScript("window.scrollBy(0,200);");
				
				Actions f=new Actions(driver);
				WebElement element = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[contains(@class,'dhx_grid-row')]//descendant::span[contains(@class,'cntx_menu netposition_context ')]"));
				
				f.moveToElement(element).perform();
				Thread.sleep(1000);
				f.click(element).perform();
				
				
				WebDriverWait wait7 = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
		        WebElement element1 = wait7.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Info')]")));
				
				
				f.moveToElement(element1).perform();
				
				js.executeScript("arguments[0].click();", element1);
				Thread.sleep(1000);
				
			}
			
			
			
		}
			
			
			WebElement element2 = driver.findElement(By.xpath("//li[contains(text(),'Net qty')]//child::span"));
			String text1 = element2.getText();
			String s = text1.replaceAll("[^0-9.-]", "");
			double netQty = Double.parseDouble(s);
			
			WebElement element21 = driver.findElement(By.xpath("(//li[contains(text(),'Qty')]//child::span)[1]"));
			String text2 = element21.getText();
			String s1 = text2.replaceAll("[^0-9.-]", "");
			double bfQty = Double.parseDouble(s1);
			
			WebElement elem = driver.findElement(By.xpath("(//li[contains(text(),'Qty')]//child::span)[2]"));
			String text3 = elem.getText();
			String s2 = text3.replaceAll("[^0-9.-]", "");
			double buyQty = Double.parseDouble(s2);
			
			WebElement elem1 = driver.findElement(By.xpath("(//li[contains(text(),'Qty')]//child::span)[3]"));
			String text4 = elem1.getText();
			String s3 = text4.replaceAll("[^0-9.-]", "");
			double sellQty = Double.parseDouble(s3);
			
			WebElement elem11 = driver.findElement(By.xpath("(//li[contains(text(),'Avg price')]//child::span)[1]"));
			String text41 = elem11.getText();
			String s31 = text41.replaceAll("[^0-9.-]", "");
			double buyAvePrice = Double.parseDouble(s31);
			
			WebElement elem111 = driver.findElement(By.xpath("(//li[contains(text(),'Avg price')]//child::span)[2]"));
			String text411 = elem111.getText();
			String s311 = text411.replaceAll("[^0-9.-]", "");
			double sellAvePrice = Double.parseDouble(s311);
			
			WebElement elem2 = driver.findElement(By.xpath("//li[text()='Price']//child::span"));
			String tex = elem2.getText();
			String ss = tex.replaceAll("[^0-9.-]", "");
			double bfAvePrice = Double.parseDouble(ss);
	
            if (netQty==0) {
				
				
				if (bfQty==0 && buyQty==sellQty) {
					
					String p = "\u001B[33m";
					System.out.println(p+"User has squared off "+name+" trading positions across all segments for today.");
					
					Thread.sleep(1000);
					WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
					JavascriptExecutor js = (JavascriptExecutor) driver;
				    js.executeScript("arguments[0].click();", element3);
					
				}
				
				else if (bfQty>0 && sellQty==bfQty ) {  
					
					String p = "\u001B[33m";
					System.out.println(p+"User has squared off "+name+" trading positions across all segments for today.");
					
					Thread.sleep(1000);
					WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
					JavascriptExecutor js = (JavascriptExecutor) driver;
				    js.executeScript("arguments[0].click();", element3);
					
				}
				
               else if (bfQty<0 && buyQty==bfQty ) {
					
					String p = "\u001B[33m";
					System.out.println(p+"User has squared off "+name+" trading positions across all segments for today.");
					
					Thread.sleep(1000);
					WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
					JavascriptExecutor js = (JavascriptExecutor) driver;
				    js.executeScript("arguments[0].click();", element3);
					
				}
				
				
               else if (bfQty!=0 && buyQty!=0 || sellQty!=0  ) {
					
					String p = "\u001B[33m";
					System.out.println(p+"User has squared off "+name+" trading positions across all segments for today.");
					
					Thread.sleep(1000);
					WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
					JavascriptExecutor js = (JavascriptExecutor) driver;
				    js.executeScript("arguments[0].click();", element3);
					
				}
				
				
				
			}

//================================================================================
			
            else if(netQty>0) {    //+ (Positive)  Long
            	
            	
            	String d = "\u001B[0m";
				
            	
				
				WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
				JavascriptExecutor js = (JavascriptExecutor) driver;
			    js.executeScript("arguments[0].click();", element3);
			    
			    Actions f=new Actions(driver);
				WebElement element = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[contains(@class,'dhx_grid-row')]//descendant::span[contains(@class,'cntx_menu netposition_context ')]"));
				element.click();
				Thread.sleep(500);
				
				WebDriverWait wait7 = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
		        WebElement element1 = wait7.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Depth']")));
				
				
				f.moveToElement(element1).perform();
				f.click(element1).perform();
				Thread.sleep(1000);
			    
				WebElement element4 = driver.findElement(By.xpath("//div[@class='close_price']"));
				String gh = element4.getText();
				
				Thread.sleep(1000);
		        String value = gh.replaceAll("[^0-9.-]", "").trim();
				double yc = Double.parseDouble(value);
				System.out.println(d+name+" Stock to Yesterday close Value : "+yc);
				
				WebElement element5 = driver.findElement(By.xpath("//button[@data-dhx-id='close']"));
				element5.click();
				
				try {
					
					 //Actions f=new Actions(driver);
					WebElement element11 = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[contains(@class,'dhx_grid-row')]//descendant::span[contains(@class,'cntx_menu netposition_context ')]"));
					element11.click();
					Thread.sleep(500);
					
					//WebDriverWait wait7 = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
			        WebElement kkkk = wait7.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Buy']")));
					
					
					f.moveToElement(kkkk).perform();
					f.click(kkkk).perform();
					Thread.sleep(1000);
				    
					WebElement llm = driver.findElement(By.xpath("//div[@class='lot']"));
					String gh1 = llm.getText();
					String[] parts1 = gh1.split("=");
			        String value1 = parts1[1].replaceAll("[^0-9.-]", "").trim();
					double lot = Double.parseDouble(value1);
					System.out.println(d+name+" Stock to Lot Size : "+lot);
					
					WebElement elements5 = driver.findElement(By.xpath("//button[@data-dhx-id='close']"));
					elements5.click();
					
					WebElement element111 = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[@class='dhx_grid-row ']//descendant::span[contains(@class,'ltp')]"));
	   				String ltps = element111.getText();
	   				String bn = ltps.split(" ")[0];
	   				double ltp = Double.parseDouble(bn);
					System.out.println(d+name+" Stock to LTP Value : "+ltp);
					
					
					double b1 = ltp-yc;
					double b2 = b1*netQty;
					double c = b2*lot;
					
					
					String hj11 = String.format("%.2f", c);
					String stringValue11 = hj11.replaceAll("[^0-9.-]", "");
					double pl = Double.parseDouble(stringValue11);
					
					String n = "\u001B[34m";
					//System.out.println(n+"Profit and Loss value is : "+pl);
					
					
					WebElement elemen = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[@class='dhx_grid-row ']//descendant::div[contains(@data-dhx-col-id,'DayPL')]//child::div"));
	         		String pl1 = elemen.getText();
					String ff = pl1.replaceAll("[^0-9.-]", "");
					double hg = Double.parseDouble(ff);
					System.out.println(n+name+" Stock to Todays P&L Value : "+hg);
					
					if (pl==hg) {
						
						String purple = "\u001B[35m";
						System.out.println(purple+"The Calculated Todays P/L value matches the value shown in the frontend : "+pl);
						
					}
					
					else {
						
						//System.out.println(blue+"Navia Todays P/L Value is : "+hg);
						 String red = "\u001B[31m"; 
						System.err.println(red+"The Calculated Todays P/L value doesn't matches the value shown in the frontend : "+pl);
						
					}
					
				} catch (Exception e) {
					
					WebElement element111 = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[@class='dhx_grid-row ']//descendant::span[contains(@class,'ltp')]"));
	   				String ltps = element111.getText();
	   				String hjk = ltps.split(" ")[0];
	   				String bn = hjk.replaceAll("[^0-9.-]", "");
	   				double ltp = Double.parseDouble(bn);
					System.out.println(d+name+" Stock to LTP Value : "+ltp);
					
					
					double b1 = ltp-yc;
					double c = b1*netQty;
					
					
					String hj11 = String.format("%.2f", c);
					String stringValue11 = hj11.replaceAll("[^0-9.-]", "");
					double pl = Double.parseDouble(stringValue11);
					
					String n = "\u001B[34m";
					//System.out.println(n+"Profit and Loss value is : "+pl);
					
					
					WebElement elemen = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[@class='dhx_grid-row ']//descendant::div[contains(@data-dhx-col-id,'DayPL')]//child::div"));
	         		String pl1 = elemen.getText();
					String ff = pl1.replaceAll("[^0-9.-]", "");
					double hg = Double.parseDouble(ff);
					System.out.println(n+name+" Stock to Todays P&L Value : "+hg);
					
					if (pl==hg) {
						
						String purple = "\u001B[35m";
						System.out.println(purple+"The Calculated Todays P/L value matches the value shown in the frontend : "+pl);
						
					}
					
					else {
						
						//System.out.println(blue+"Navia Todays P/L Value is : "+hg);
						 String red = "\u001B[31m"; 
						System.err.println(red+"The Calculated Todays P/L value doesn't matches the value shown in the frontend : "+pl);
						
					}
					
				}
				
				
				
			
        	   
            	
            	
            	
        	   
        	   

              }
            
//================================================================================
			
            else if(netQty<0) {    //- (Negative)  Short
            	
            	
				
                 String d = "\u001B[0m";
				
            	
				
				WebElement element3 = driver.findElement(By.xpath("//a[text()='Close']"));
				JavascriptExecutor js = (JavascriptExecutor) driver;
			    js.executeScript("arguments[0].click();", element3);
			    
			    Actions f=new Actions(driver);
				WebElement element = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[contains(@class,'dhx_grid-row')]//descendant::span[contains(@class,'cntx_menu netposition_context ')]"));
				element.click();
				Thread.sleep(500);
				
				WebDriverWait wait7 = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
		        WebElement element1 = wait7.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Depth']")));
				
				
				f.moveToElement(element1).perform();
				f.click(element1).perform();
				Thread.sleep(1000);
			    
				WebElement element4 = driver.findElement(By.xpath("//div[@class='close_price']"));
				String gh = element4.getText();
				
				Thread.sleep(1000);
		        String value = gh.replaceAll("[^0-9.-]", "").trim();
				double yc = Double.parseDouble(value);
				System.out.println(d+name+" Stock to Yesterday close Value : "+yc);
				
				WebElement element5 = driver.findElement(By.xpath("//button[@data-dhx-id='close']"));
				element5.click();
				
				try {
					
					 //Actions f=new Actions(driver);
					WebElement element11 = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[contains(@class,'dhx_grid-row')]//descendant::span[contains(@class,'cntx_menu netposition_context ')]"));
					element11.click();
					Thread.sleep(500);
					
					//WebDriverWait wait7 = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
			        WebElement kkkk = wait7.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Buy']")));
					
					
					f.moveToElement(kkkk).perform();
					f.click(kkkk).perform();
					Thread.sleep(1000);
				    
					WebElement llm = driver.findElement(By.xpath("//div[@class='lot']"));
					String gh1 = llm.getText();
					String[] parts1 = gh1.split("=");
			        String value1 = parts1[1].replaceAll("[^0-9.-]", "").trim();
					double lot = Double.parseDouble(value1);
					System.out.println(d+name+" Stock to Lot Size : "+lot);
					
					WebElement elements5 = driver.findElement(By.xpath("//button[@data-dhx-id='close']"));
					elements5.click();
					
					WebElement element111 = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[@class='dhx_grid-row ']//descendant::span[contains(@class,'ltp')]"));
	   				String ltps = element111.getText();
	   				String bn = ltps.split(" ")[0];
	   				double ltp = Double.parseDouble(bn);
					System.out.println(d+name+" Stock to LTP Value : "+ltp);
					
					
					double b1 = ltp-yc;
					double b2 = b1*netQty;
					double c = b2*lot;
					
					
					String hj11 = String.format("%.2f", c);
					String stringValue11 = hj11.replaceAll("[^0-9.-]", "");
					double pl = Double.parseDouble(stringValue11);
					
					String n = "\u001B[34m";
					//System.out.println(n+"Profit and Loss value is : "+pl);
					
					
					WebElement elemen = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[@class='dhx_grid-row ']//descendant::div[contains(@data-dhx-col-id,'DayPL')]//child::div"));
	         		String pl1 = elemen.getText();
					String ff = pl1.replaceAll("[^0-9.-]", "");
					double hg = Double.parseDouble(ff);
					System.out.println(n+name+" Stock to Todays P&L Value : "+hg);
					
					if (pl==hg) {
						
						String purple = "\u001B[35m";
						System.out.println(purple+"The Calculated Todays P/L value matches the value shown in the frontend : "+pl);
						
					}
					
					else {
						
						 String blue = "\u001B[34m";
						//System.out.println(blue+"Navia Todays P/L Value is : "+hg);
						 String red = "\u001B[31m"; 
						System.err.println(red+"The Calculated Todays P/L value doesn't matches the value shown in the frontend : "+pl);
						
					}
					
				} catch (Exception e) {
					
					WebElement element111 = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[@class='dhx_grid-row ']//descendant::span[contains(@class,'ltp')]"));
	   				String ltps = element111.getText();
	   				String bn = ltps.split(" ")[0];
	   				double ltp = Double.parseDouble(bn);
					System.out.println(d+name+" Stock to LTP Value : "+ltp);
					
					
					double b1 = ltp-yc;
					double c = b1*netQty;
					
					
					String hj11 = String.format("%.2f", c);
					String stringValue11 = hj11.replaceAll("[^0-9.-]", "");
					double pl = Double.parseDouble(stringValue11);
					
					String n = "\u001B[34m";
					//System.out.println(n+"Profit and Loss value is : "+pl);
					
					
					WebElement elemen = driver.findElement(By.xpath("//span[contains(text(),'"+name+"')]//ancestor::div[@class='dhx_grid-row ']//descendant::div[contains(@data-dhx-col-id,'DayPL')]//child::div"));
	         		String pl1 = elemen.getText();
					String ff = pl1.replaceAll("[^0-9.-]", "");
					double hg = Double.parseDouble(ff);
					System.out.println(n+name+" Stock to Todays P&L Value : "+hg);
					
					if (pl==hg) {
						
						String purple = "\u001B[35m";
						System.out.println(purple+"The Calculated Todays P/L value matches the value shown in the frontend : "+pl);
						
					}
					
					else {
						
						 String blue = "\u001B[34m";
						//System.out.println(blue+"Navia Todays P/L Value is : "+hg);
						 String red = "\u001B[31m"; 
						System.err.println(red+"The Calculated Todays P/L value doesn't matches the value shown in the frontend : "+pl);
						
					}
					
				}
				
			
	
			
	}
		
		
	   
		
		
	}
	
	}

	
	
	
	
	
	
	
	
	
	

}
