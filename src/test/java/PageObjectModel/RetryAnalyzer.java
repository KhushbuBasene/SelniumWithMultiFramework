package PageObjectModel;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer{
	int Count=0;
	int maxCount=2;

	@Override
	public boolean retry(ITestResult result) {
		if(Count<maxCount)
		{
			Count++;
			return true;
		}
		return false;
	}

}
