package TestNG;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer{
	int Count=0;
	int maxCount=2;

	@Override
	public boolean retry(ITestResult result) {    //This method return False by defalt
		if(Count<maxCount)
		{
			Count++;
			return true;
		}
		return false;
	}

}



/*
 Parameters:result, The result of the test method that just ran.
 Returns:true if the test method has to be retried, false otherwise.
 
 In actual Test class we have to provide retryAnalyzer = RetryAnalyzer.class if we suspect that TC will fail	
 i.e We need to add retryAnalyzer to every test.
 
 */
