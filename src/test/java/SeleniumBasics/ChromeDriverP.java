package SeleniumBasics;

import org.openqa.selenium.WebDriver;

public class ChromeDriverP implements WebDriver1{

	public static void main(String[] args) {
		
		ChromeDriverP driver=new ChromeDriverP();
		driver.WebDrivermethodA();
		
		WebDriver1 d=new ChromeDriverP();
		d.notify(); //webdriver and object class
		/**	ChromeDriver driver1=new ChromeDriver();
		driver1.location(); --you will get methods of chromiunDriver class and RemoteWebDriver class and Object class
			
		FirefoxDriver driver2=new FirefoxDriver();
		driver2.close(); */
		
	}
	
	public void ChromeMethodA()
	{
		System.out.println("method1");
	}
	
	public void ChromeMethodB()
	{
		System.out.println("method2");
	}

	@Override
	public void WebDrivermethodA() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void WebDrivermethodB() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void WebDrivermethodC() {
		// TODO Auto-generated method stub
		
	}

}
