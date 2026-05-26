import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DemoApachePoi 
{
	

	public static void main(String[] args) throws IOException, InterruptedException
	
	{  FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\testdata\\Selenium_Test_Edge.xlsx");
		
	    XSSFWorkbook wbo = new XSSFWorkbook(file);
	    XSSFSheet wso = wbo.getSheet("Sheet2");
	     
	    /*
	    int totalRows = wso.getLastRowNum();
	    int totalCells = wso.getRow(1).getLastCellNum();
	    
	    System.out.println("Number of Rows"+totalRows);
	    System.out.println("Number of Cells"+totalCells);
	     */		
        Row r;
        
        r = wso.getRow(1);
        
        String un = r.getCell(0).getStringCellValue();
        String pwd = r.getCell(1).getStringCellValue();
          
      // Normal Execution of login to OrangeHRM by using Excel    
		/*
	    WebDriverManager.chromedriver().setup();

        WebDriver driver;
       
         driver = new ChromeDriver();
        
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		Thread.sleep(3000, 100);
		driver.findElement(By.name("username")).sendKeys(un);
		driver.findElement(By.name("password")).sendKeys(pwd);
		driver.findElement(By.xpath(".//button[@type='submit']")).click();
		
		driver.close();
		*/		
		
     //Sequential Execution Using forLoop
        
       /* String[] browsers = {"chrome","firefox","edge"};
        
        for (String browser : browsers) 
        
        {
        	WebDriver driver = null;
        	
        	if (browser.equalsIgnoreCase("chrome"))
        	{
                driver = new ChromeDriver();
        System.out.println("successfully executed in chrome browser");

        		
			} else if (browser.equalsIgnoreCase("firefox"))
			{
				driver = new FirefoxDriver();
		 System.out.println("successfully executed in firefox browser");
			}
			else if (browser.equalsIgnoreCase("edge"))
			{
			    driver = new EdgeDriver();	
		 System.out.println("successfully executed in edge browser"); 	    
			}
        	
        	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    		
    		Thread.sleep(3000, 100);
    		driver.findElement(By.name("username")).sendKeys(un);
    		driver.findElement(By.name("password")).sendKeys(pwd);
    		driver.findElement(By.xpath(".//button[@type='submit']")).click();
    		
    		driver.close();		
			
        }*/
        
        //Simultaneously executing of browsers
       /* Difference - Approach -	Execution Type
        1) Only for loop ==	Sequential
        2) for loop + Thread	== Parallel/Simultaneous
        */
                
         
        String[] browsers = {"chrome","firefox","edge"};
        
        for (String browser : browsers)
       {
			
		
        Thread t = new Thread(() -> {
        
        	WebDriver driver = null;
        	
        	if (browser.equalsIgnoreCase("chrome"))
        	{
			  driver = new ChromeDriver();
			  System.out.println("successfully executed in chrome browser");
			}
        	else if (browser.equalsIgnoreCase("firefox"))
        	{
				driver = new FirefoxDriver();
				System.out.println("successfully executed in Firefox browser");
			}else if (browser.equalsIgnoreCase("edge"))
			{
			   driver= new EdgeDriver();
			   System.out.println("successfully executed in Edge browser");
			}
        	
             driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
             
             
    		
    		try {
    			
				Thread.sleep(3000, 100);
				driver.manage().window().maximize();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
    		driver.findElement(By.name("username")).sendKeys(un);
    		driver.findElement(By.name("password")).sendKeys(pwd);
    		driver.findElement(By.xpath(".//button[@type='submit']")).click();
    		
    		driver.quit();
    		
        });
         
         t.start();
         
        
        } 
        
        
	}
	
}
